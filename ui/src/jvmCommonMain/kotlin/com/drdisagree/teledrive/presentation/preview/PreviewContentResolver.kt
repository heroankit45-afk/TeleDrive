package com.drdisagree.teledrive.presentation.preview

import com.drdisagree.teledrive.core.media.ThumbnailStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import com.drdisagree.teledrive.resources.Res
import com.drdisagree.teledrive.resources.preview_archive_failed
import com.drdisagree.teledrive.resources.preview_document_empty
import com.drdisagree.teledrive.resources.preview_document_failed
import com.drdisagree.teledrive.presentation.preview.document.CsvReader
import com.drdisagree.teledrive.presentation.preview.document.DocumentContent
import com.drdisagree.teledrive.presentation.preview.document.DocumentFormat
import com.drdisagree.teledrive.presentation.preview.document.DocxReader
import com.drdisagree.teledrive.presentation.preview.document.EpubReader
import com.drdisagree.teledrive.presentation.preview.document.OdpReader
import com.drdisagree.teledrive.presentation.preview.document.OdsReader
import com.drdisagree.teledrive.presentation.preview.document.OdtReader
import com.drdisagree.teledrive.presentation.preview.document.PptxReader
import com.drdisagree.teledrive.presentation.preview.document.RtfReader
import com.drdisagree.teledrive.presentation.preview.document.SheetContent
import com.drdisagree.teledrive.presentation.preview.document.XlsxReader
import com.drdisagree.teledrive.resources.preview_fetch_failed
import com.drdisagree.teledrive.resources.preview_no_copy_available
import com.drdisagree.teledrive.resources.preview_no_preview_for_type
import com.drdisagree.teledrive.resources.preview_only_zip
import com.drdisagree.teledrive.resources.preview_read_failed
import com.drdisagree.teledrive.core.common.SafeLog
import com.drdisagree.teledrive.core.files.AppStoragePaths
import com.drdisagree.teledrive.core.files.FileNameUtils
import com.drdisagree.teledrive.core.crypto.CryptoKeys
import com.drdisagree.teledrive.core.crypto.StreamCrypto
import com.drdisagree.teledrive.core.crypto.WrappedKeyRepository
import com.drdisagree.teledrive.core.dispatchers.DispatcherProvider
import com.drdisagree.teledrive.core.files.MimeTypes
import com.drdisagree.teledrive.core.media.ApkIconExtractor
import com.drdisagree.teledrive.core.media.MediaPart
import com.drdisagree.teledrive.core.telegram.TelegramClient
import com.drdisagree.teledrive.core.telegram.TelegramDownloadEvent
import com.drdisagree.teledrive.data.local.dao.CacheDao
import com.drdisagree.teledrive.data.local.dao.FilePartDao
import com.drdisagree.teledrive.data.local.entity.CacheEntryEntity
import com.drdisagree.teledrive.data.local.entity.CacheEntryType
import com.drdisagree.teledrive.domain.model.DriveFile
import com.drdisagree.teledrive.domain.model.FileCategory
import com.drdisagree.teledrive.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import net.lingala.zip4j.ZipFile
import java.io.File

/** Original local files are always plaintext; only remote copies and caches are ever encrypted. */
class PreviewContentResolver(
    private val storagePaths: AppStoragePaths,
    private val telegramClient: TelegramClient,
    private val streamCrypto: StreamCrypto,
    private val wrappedKeyRepository: WrappedKeyRepository,
    private val cacheDao: CacheDao,
    private val filePartDao: FilePartDao,
    private val settingsRepository: SettingsRepository,
    private val thumbnailStore: ThumbnailStore,
    private val dispatchers: DispatcherProvider
) {

    private val scope = CoroutineScope(SupervisorJob() + dispatchers.io)

    fun resolve(file: DriveFile): Flow<PreviewContent> = flow {
        emit(PreviewContent.Loading)
        val localPath = file.localPath?.takeIf { File(it).exists() }
        if (localPath != null) {
            emit(fromLocal(file, localPath))
            return@flow
        }

        val remoteFileId = file.remoteFileId
        if (!file.hasRemoteCopy || remoteFileId == null) {
            emit(PreviewContent.Failed(Res.string.preview_no_copy_available))
            return@flow
        }

        val prefs = settingsRepository.preferences.first()
        val isMedia = file.category == FileCategory.VIDEO || file.category == FileCategory.AUDIO
        val parts = if (isMedia) filePartDao.partsOf(file.id) else emptyList()

        if (prefs.streamBeforeDownload && isMedia && parts.isNotEmpty()) {
            val mediaParts = parts.mapNotNull { part ->
                part.remoteFileId?.let { MediaPart(it, part.plainOffset, part.plainSize) }
            }
            if (mediaParts.size == parts.size &&
                (!file.isEncrypted || wrappedKeyRepository.exists(CryptoKeys.CONTENT))
            ) {
                captureVideoFrame(file, mediaParts)
                emit(
                    PreviewContent.StreamedMedia(
                        remoteFileId = remoteFileId,
                        isAudio = file.category == FileCategory.AUDIO,
                        parts = mediaParts,
                        encrypted = file.isEncrypted
                    )
                )
                return@flow
            }
        }

        if (prefs.streamBeforeDownload && isMedia && parts.isEmpty()) {
            if (!file.isEncrypted) {
                emit(
                    PreviewContent.StreamedMedia(
                        remoteFileId = remoteFileId,
                        isAudio = file.category == FileCategory.AUDIO
                    )
                )
                return@flow
            }

            if (wrappedKeyRepository.exists(CryptoKeys.CONTENT)) {
                val single = listOf(MediaPart(remoteFileId, 0, file.sizeBytes))
                captureVideoFrame(file, single)
                emit(
                    PreviewContent.StreamedMedia(
                        remoteFileId = remoteFileId,
                        isAudio = file.category == FileCategory.AUDIO,
                        parts = single,
                        encrypted = true
                    )
                )
                return@flow
            }
        }

        // Only small files are fetched on open, so browsing stays instant and a large transfer
        // never starts unasked.
        val limit = if (MimeTypes.isPdf(file.mimeType)) PDF_AUTO_OPEN_LIMIT else AUTO_PREVIEW_LIMIT
        val autoFetchable = file.sizeBytes <= limit &&
                (MimeTypes.isImage(file.mimeType) ||
                        MimeTypes.isText(file.mimeType) ||
                        MimeTypes.isPdf(file.mimeType) ||
                        DocumentFormat.of(file.name) != null ||
                        MimeTypes.isApk(file.mimeType, file.name))
        if (!autoFetchable) {
            emit(PreviewContent.RequiresDownload(file.sizeBytes))
            return@flow
        }

        val cached = fetchToCache(file) { transferred, total ->
            emit(PreviewContent.DownloadProgress(transferred, total))
        }
        if (cached == null) {
            emit(PreviewContent.Failed(Res.string.preview_fetch_failed))
        } else if (cached.encrypted) {
            emit(fromEncryptedCache(file, cached.file))
        } else {
            emit(fromLocal(file, cached.file.absolutePath))
        }
    }
        .catch { failure ->
            SafeLog.w(TAG, "Preview failed", failure)
            emit(PreviewContent.Failed(Res.string.preview_fetch_failed))
        }
        .flowOn(dispatchers.io)

    private fun captureVideoFrame(file: DriveFile, parts: List<MediaPart>) {
        if (!file.isEncrypted || file.category != FileCategory.VIDEO) return
        scope.launch {
            runCatching { thumbnailStore.storeFromStream(file.id, parts, encrypted = true) }
        }
    }

    private fun fromLocal(file: DriveFile, path: String): PreviewContent = when {
        MimeTypes.isImage(file.mimeType) -> PreviewContent.Image(File(path))
        MimeTypes.isVideo(file.mimeType) -> PreviewContent.LocalMedia(path, isAudio = false)
        MimeTypes.isAudio(file.mimeType) -> PreviewContent.LocalMedia(path, isAudio = true)
        MimeTypes.isPdf(file.mimeType) -> PreviewContent.Pdf(path)
        DocumentFormat.of(file.name) != null -> readDocument(path, file.name)
        MimeTypes.isText(file.mimeType) -> readText(path)
        MimeTypes.isArchive(file.mimeType) -> readArchive(file, path)
        MimeTypes.isApk(file.mimeType, file.name) -> readApk(path)
        else -> PreviewContent.Unsupported(Res.string.preview_no_preview_for_type)
    }

    /** Office and e-book files are read into blocks or sheets, never rendered as raw XML. */
    private fun readDocument(path: String, name: String): PreviewContent {
        val format = DocumentFormat.of(name) ?: return PreviewContent.Unsupported(Res.string.preview_no_preview_for_type)
        return runCatching {
            val source = File(path)
            when (format) {
                DocumentFormat.DOCX -> document(DocxReader.read(source))
                DocumentFormat.ODT -> document(OdtReader.read(source))
                DocumentFormat.PPTX -> document(PptxReader.read(source))
                DocumentFormat.ODP -> document(OdpReader.read(source))
                DocumentFormat.EPUB -> document(EpubReader.read(source))
                DocumentFormat.RTF -> document(RtfReader.read(source))
                DocumentFormat.XLSX -> spreadsheet(XlsxReader.read(source))
                DocumentFormat.ODS -> spreadsheet(OdsReader.read(source))
                DocumentFormat.CSV -> spreadsheet(CsvReader.read(source, ',', name))
                DocumentFormat.TSV -> spreadsheet(CsvReader.read(source, '\t', name))
            }
        }.getOrElse { failure ->
            SafeLog.w(TAG, "Document preview failed", failure)
            PreviewContent.Failed(Res.string.preview_document_failed)
        }
    }

    private fun document(content: DocumentContent): PreviewContent =
        if (content.blocks.isEmpty()) {
            PreviewContent.Unsupported(Res.string.preview_document_empty)
        } else {
            PreviewContent.Document(content)
        }

    private fun spreadsheet(sheets: List<SheetContent>): PreviewContent =
        if (sheets.all { sheet -> sheet.rows.all { row -> row.all(String::isBlank) } }) {
            PreviewContent.Unsupported(Res.string.preview_document_empty)
        } else {
            PreviewContent.Spreadsheet(sheets.filter { it.rows.isNotEmpty() }.ifEmpty { sheets })
        }

    private fun readApk(path: String): PreviewContent = runCatching {
        val file = File(path)
        val iconBytes = ApkIconExtractor.extractIconBytes(file)
        if (iconBytes != null) {
            PreviewContent.Image(iconBytes)
        } else {
            PreviewContent.Unsupported(Res.string.preview_no_preview_for_type)
        }
    }.getOrElse { PreviewContent.Unsupported(Res.string.preview_no_preview_for_type) }

    private fun readText(path: String): PreviewContent = runCatching {
        val target = File(path)
        val truncated = target.length() > TEXT_LIMIT
        val bytes = target.inputStream().use { stream ->
            val buffer = ByteArray(TEXT_LIMIT)
            var read = 0
            while (read < TEXT_LIMIT) {
                val count = stream.read(buffer, read, TEXT_LIMIT - read)
                if (count <= 0) break
                read += count
            }
            buffer.copyOf(read)
        }
        PreviewContent.PlainText(String(bytes, Charsets.UTF_8), truncated)
    }.getOrElse { PreviewContent.Failed(Res.string.preview_read_failed) }

    private fun readArchive(file: DriveFile, path: String): PreviewContent {
        if (file.mimeType != "application/zip") {
            return PreviewContent.Unsupported(Res.string.preview_only_zip)
        }
        return runCatching {
            val entries = ZipFile(path).fileHeaders.map { header ->
                ArchiveEntry(
                    name = header.fileName,
                    sizeBytes = header.uncompressedSize,
                    compressedBytes = header.compressedSize,
                    isDirectory = header.isDirectory
                )
            }
            PreviewContent.Archive(entries, "ZIP")
        }.getOrElse { PreviewContent.Failed(Res.string.preview_archive_failed) }
    }

    private data class CachedPreview(val file: File, val encrypted: Boolean)

    private fun fromEncryptedCache(file: DriveFile, cached: File): PreviewContent = runCatching {
        val key = wrappedKeyRepository.get(CryptoKeys.CACHE) ?: error("Cache key missing")
        val bytes = java.io.ByteArrayOutputStream().also { output ->
            cached.inputStream().buffered().use { streamCrypto.decryptStream(key, it, output) }
        }.toByteArray()
        when {
            MimeTypes.isImage(file.mimeType) -> PreviewContent.Image(bytes)
            DocumentFormat.of(file.name) != null -> {
                val temp = File.createTempFile("doc-preview-", ".bin", storagePaths.cacheDir)
                try { temp.writeBytes(bytes); readDocument(temp.absolutePath, file.name) } finally { temp.delete() }
            }
            MimeTypes.isText(file.mimeType) -> PreviewContent.PlainText(
                String(bytes.copyOf(minOf(bytes.size, TEXT_LIMIT)), Charsets.UTF_8), bytes.size > TEXT_LIMIT
            )
            MimeTypes.isApk(file.mimeType, file.name) -> {
                val temp = File.createTempFile("apk-preview-", ".apk", storagePaths.cacheDir)
                try { temp.writeBytes(bytes); readApk(temp.absolutePath) } finally { temp.delete() }
            }
            else -> PreviewContent.Unsupported(Res.string.preview_no_preview_for_type)
        }
    }.getOrElse { PreviewContent.Failed(Res.string.preview_read_failed) }

    private suspend fun fetchToCache(
        file: DriveFile,
        onProgress: suspend (Long, Long) -> Unit
    ): CachedPreview? {
        val previewDir = File(storagePaths.cacheDir, "previews").apply { mkdirs() }
        val version = file.remoteUniqueId ?: file.messageId?.toString()
        val prefix = "${file.id}-$version-"
        val sealCache = file.isEncrypted
        val suffix = if (sealCache) ".cache" else ""
        // Keep the whole name inside the 255-byte limit, extension and cache suffix included.
        val safeName = FileNameUtils.fitBytes(
            FileNameUtils.sanitize(file.name),
            MAX_FILE_NAME_BYTES - prefix.encodeToByteArray().size - suffix.encodeToByteArray().size
        )
        val target = File(previewDir, prefix + safeName + suffix)
        if (target.exists() && target.length() > 0) {
            cacheDao.touch(target.absolutePath, System.currentTimeMillis())
            return CachedPreview(target, sealCache)
        }
        dropOlderPreviews(file.id, target)

        var tdlibPath: String? = null
        telegramClient.downloadDocument(file.remoteFileId ?: return null)
            .collect { event ->
                when (event) {
                    is TelegramDownloadEvent.Progress ->
                        onProgress(event.transferredBytes, event.totalBytes)

                    is TelegramDownloadEvent.Completed -> tdlibPath = event.localPath
                }
            }
        val source = tdlibPath?.let(::File)?.takeIf { it.exists() }
        if (source == null) {
            runCatching { telegramClient.deleteLocalCopy(file.remoteFileId ?: return@runCatching) }
            return null
        }

        val success = runCatching {
            if (file.isEncrypted) {
                val contentKey = wrappedKeyRepository.get(CryptoKeys.CONTENT)
                    ?: error("Encryption key missing")
                val cacheKey = wrappedKeyRepository.getOrCreate(CryptoKeys.CACHE)
                val plainBuffer = java.io.ByteArrayOutputStream()
                source.inputStream().buffered().use { input ->
                    streamCrypto.decryptStream(contentKey, input, plainBuffer)
                }
                val plainBytes = plainBuffer.toByteArray()
                runCatching { thumbnailStore.storeFromDecryptedBytes(file.id, plainBytes) }
                java.io.ByteArrayInputStream(plainBytes).use { plainIn ->
                    target.outputStream().buffered().use { out ->
                        streamCrypto.encryptStream(cacheKey, plainIn, out)
                    }
                }
            } else {
                source.copyTo(target, overwrite = true)
            }
        }.isSuccess

        runCatching { telegramClient.deleteLocalCopy(file.remoteFileId ?: return@runCatching) }
        if (!success) {
            target.delete()
            return null
        }
        val now = System.currentTimeMillis()
        cacheDao.upsert(
            CacheEntryEntity(
                path = target.absolutePath,
                fileId = file.id,
                type = CacheEntryType.PREVIEW,
                sizeBytes = target.length(),
                encrypted = sealCache,
                createdAt = now,
                lastAccessAt = now
            )
        )
        return CachedPreview(target, sealCache)
    }

    private suspend fun dropOlderPreviews(fileId: String, current: File) {
        cacheDao.byFileId(fileId)
            .filter { it.type == CacheEntryType.PREVIEW && it.path != current.absolutePath }
            .forEach { entry ->
                File(entry.path).delete()
                cacheDao.delete(entry.path)
            }
    }

    companion object {
        private const val TAG = "PreviewContent"
        private const val AUTO_PREVIEW_LIMIT = 10L * 1024 * 1024
        private const val MAX_FILE_NAME_BYTES = 255

        /** PDFs open straight from the cloud up to this size; bigger ones ask first. */
        private const val PDF_AUTO_OPEN_LIMIT = 100L * 1024 * 1024
        private const val TEXT_LIMIT = 256 * 1024
    }
}
