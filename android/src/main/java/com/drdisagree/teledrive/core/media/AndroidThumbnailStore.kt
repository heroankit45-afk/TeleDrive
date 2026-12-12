package com.drdisagree.teledrive.core.media

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.graphics.drawable.Drawable
import android.media.MediaMetadataRetriever
import android.media.ThumbnailUtils
import android.os.Build
import android.os.ParcelFileDescriptor
import android.util.Size
import com.drdisagree.teledrive.core.common.SafeLog
import com.drdisagree.teledrive.core.crypto.CryptoKeys
import com.drdisagree.teledrive.core.crypto.StreamCrypto
import com.drdisagree.teledrive.core.crypto.WrappedKeyRepository
import com.drdisagree.teledrive.core.files.MimeTypes
import com.drdisagree.teledrive.core.files.Urls
import com.drdisagree.teledrive.core.telegram.TelegramClient
import com.drdisagree.teledrive.core.telegram.TelegramDownloadEvent
import com.drdisagree.teledrive.data.local.dao.FileDao
import com.drdisagree.teledrive.data.local.dao.ThumbnailDao
import com.drdisagree.teledrive.data.local.entity.FileEntity
import com.drdisagree.teledrive.data.local.entity.ThumbnailEntity
import com.drdisagree.teledrive.domain.repository.SettingsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * Cache files are sealed when thumbnail encryption is on, so private media never sits readable in
 * the cache.
 */
class AndroidThumbnailStore(
    private val context: Context,
    private val fileDao: FileDao,
    private val thumbnailDao: ThumbnailDao,
    private val telegramClient: TelegramClient,
    private val streamCrypto: StreamCrypto,
    private val wrappedKeyRepository: WrappedKeyRepository,
    private val settingsRepository: SettingsRepository
) : ThumbnailStore {

    // Large media decoders can temporarily hold several bitmaps; serialize thumbnail work so a
    // burst of grid requests cannot multiply that peak memory use.
    private val generationSemaphore = Semaphore(1)

    override suspend fun thumbnailBytes(fileId: String): ByteArray? = thumbnailSafely {
        if (!settingsRepository.preferences.first().linkPreviews && isNote(fileId)) {
            thumbnailDao.delete(fileId)
            return@thumbnailSafely null
        }
        thumbnailDao.byFileId(fileId)?.let { cached ->
            val file = File(cached.path)
            if (file.exists()) {
                thumbnailDao.touch(fileId, System.currentTimeMillis())
                val raw = file.readBytes()
                return@thumbnailSafely if (cached.encrypted) {
                    runCatching { streamCrypto.decryptBytes(thumbnailKey(), raw) }.getOrNull()
                } else raw
            }
            thumbnailDao.delete(fileId)
        }
        generationSemaphore.withPermit { generate(fileId) }
    }

    override suspend fun uploadThumbnailFile(fileId: String): File? = thumbnailSafely {
        val bytes = thumbnailBytes(fileId) ?: return@thumbnailSafely null
        val dir = File(context.cacheDir, "upload-thumbs").apply { mkdirs() }
        val target = File(dir, "$fileId.jpg")
        if (!target.exists() || !target.readBytes().contentEquals(bytes)) {
            target.writeBytes(bytes)
        }
        target
    }

    override suspend fun telegramThumbnailFile(fileId: String): File? = thumbnailSafely {
        val bytes = thumbnailBytes(fileId) ?: return@thumbnailSafely null
        val bitmap = decodeBytesThumbnail(bytes, TELEGRAM_EDGE) ?: return@thumbnailSafely null
        val jpeg = safeToJpeg(bitmap)?.takeIf { it.size <= TELEGRAM_MAX_BYTES }
            ?: return@thumbnailSafely null
        val dir = File(context.cacheDir, "upload-thumbs").apply { mkdirs() }
        File(dir, "$fileId.tg.jpg").apply { writeBytes(jpeg) }
    }

    private suspend fun isNote(fileId: String): Boolean =
        fileDao.byId(fileId)?.let { MimeTypes.isText(it.mimeType) } == true

    private suspend fun generate(fileId: String): ByteArray? {
        val entity = fileDao.byId(fileId) ?: return null
        val bitmap = entity.localPath?.let { path ->
            val file = File(path)
            when {
                !file.exists() -> null
                MimeTypes.isText(entity.mimeType) -> if (entity.isEncrypted) null else linkThumbnail(file)
                else -> decodeThumbnail(file, entity.mimeType, entity.name)
            }
        }

        val jpegBytes = if (bitmap != null) {
            safeToJpeg(bitmap) ?: return null
        } else {
            val iconFileId = entity.iconFileId
            if (iconFileId != null) {
                fetchIconBytes(entity, iconFileId) ?: fetchRemoteThumbnail(entity)
            } else {
                fetchRemoteThumbnail(entity)
            }
        } ?: return null
        return save(fileId, jpegBytes)
    }

    override suspend fun storeFromDecrypted(fileId: String, plain: File) {
        thumbnailSafely {
            if (hasThumbnail(fileId)) return@thumbnailSafely
            val entity = fileDao.byId(fileId) ?: return@thumbnailSafely
            generationSemaphore.withPermit {
                val bitmap = decodeThumbnail(plain, entity.mimeType, entity.name)
                    ?: return@withPermit
                val jpeg = safeToJpeg(bitmap) ?: return@withPermit
                save(fileId, jpeg)
            }
        }
    }

    override suspend fun storeFromStream(fileId: String, parts: List<MediaPart>, encrypted: Boolean) {
        thumbnailSafely {
            if (hasThumbnail(fileId)) return@thumbnailSafely
            val key = if (encrypted) wrappedKeyRepository.get(CryptoKeys.CONTENT) ?: return@thumbnailSafely else null
            generationSemaphore.withPermit {
                val frame = PartedMediaByteSource(telegramClient, streamCrypto, parts, encrypted, key)
                    .use { source -> streamedVideoFrame(source) }
                    ?: return@withPermit
                val jpeg = safeToJpeg(frame) ?: return@withPermit
                save(fileId, jpeg)
            }
        }
    }

    private suspend fun hasThumbnail(fileId: String): Boolean =
        thumbnailDao.byFileId(fileId)?.let { File(it.path).exists() } == true

    private fun streamedVideoFrame(source: MediaByteSource): Bitmap? {
        val retriever = MediaMetadataRetriever()
        return try {
            retriever.setDataSource(ByteSourceMediaDataSource(source))
            boundedVideoFrame(retriever)
        } finally {
            retriever.release()
        }
    }

    private fun boundedVideoFrame(retriever: MediaMetadataRetriever): Bitmap? {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            return retriever.getScaledFrameAtTime(
                -1L,
                MediaMetadataRetriever.OPTION_CLOSEST_SYNC,
                MAX_DIMENSION,
                MAX_DIMENSION
            )?.let(::scaledToFit)
        }

        // API 26 lacks scaled-frame extraction. Avoid decoding very large source frames there;
        // missing a thumbnail is preferable to a large transient bitmap or an OOM.
        val width = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)
            ?.toIntOrNull() ?: return null
        val height = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)
            ?.toIntOrNull() ?: return null
        if (width <= 0 || height <= 0 ||
            width.toLong() * height > MAX_UNSCALED_VIDEO_PIXELS
        ) return null
        return retriever.frameAtTime?.let(::scaledToFit)
    }

    private fun scaledToFit(frame: Bitmap, maxEdge: Int = MAX_DIMENSION): Bitmap {
        val longest = maxOf(frame.width, frame.height)
        if (longest <= maxEdge) return frame
        val scale = maxEdge.toFloat() / longest
        val scaled = Bitmap.createScaledBitmap(
            frame,
            (frame.width * scale).toInt().coerceAtLeast(1),
            (frame.height * scale).toInt().coerceAtLeast(1),
            true
        )
        if (scaled !== frame) frame.recycle()
        return scaled
    }

    private fun safeToJpeg(bitmap: Bitmap): ByteArray? = try {
        ByteArrayOutputStream().use { output ->
            if (bitmap.compress(Bitmap.CompressFormat.JPEG, JPEG_QUALITY, output)) {
                output.toByteArray()
            } else {
                null
            }
        }
    } catch (_: OutOfMemoryError) {
        null
    } catch (_: Exception) {
        null
    } finally {
        if (!bitmap.isRecycled) bitmap.recycle()
    }

    /** Thumbnail-only failures must never abort the file upload/download that requested them. */
    private suspend fun <T> thumbnailSafely(block: suspend () -> T): T? = try {
        block()
    } catch (cancelled: CancellationException) {
        throw cancelled
    } catch (_: OutOfMemoryError) {
        SafeLog.w(TAG, "Thumbnail skipped after memory pressure")
        null
    } catch (failure: Exception) {
        SafeLog.w(TAG, "Thumbnail generation failed", failure)
        null
    }

    private suspend fun save(fileId: String, jpegBytes: ByteArray): ByteArray {
        val encrypt = settingsRepository.preferences.first().encryptThumbnails
        val stored = if (encrypt) {
            streamCrypto.encryptBytes(thumbnailKey(), jpegBytes)
        } else jpegBytes

        val dir = File(context.cacheDir, "thumbnails").apply { mkdirs() }
        val target = File(dir, "$fileId.thumb")
        runCatching { target.writeBytes(stored) }.onFailure { return jpegBytes }

        val now = System.currentTimeMillis()
        thumbnailDao.upsert(
            ThumbnailEntity(
                fileId = fileId,
                path = target.absolutePath,
                encrypted = encrypt,
                width = MAX_DIMENSION,
                height = MAX_DIMENSION,
                sizeBytes = stored.size.toLong(),
                generatedAt = now,
                lastAccessAt = now
            )
        )
        return jpegBytes
    }

    private suspend fun linkThumbnail(file: File): Bitmap? {
        if (file.length() > LINK_NOTE_LIMIT) return null
        if (!settingsRepository.preferences.first().linkPreviews) return null
        val url = Urls.sole(file.readText()) ?: return null
        val imagePath = telegramClient
            .linkPreview(Urls.normalize(url), withImage = true)
            ?.imagePath
            ?: return null
        return File(imagePath).takeIf { it.exists() }?.let(::decodeImageThumbnail)
    }

    private fun decodeThumbnail(file: File, mimeType: String, fileName: String): Bitmap? =
        runCatching {
            when {
                MimeTypes.isImage(mimeType) -> decodeImageThumbnail(file)
                MimeTypes.isVideo(mimeType) -> decodeVideoThumbnail(file)
                MimeTypes.isApk(mimeType, fileName) -> decodeApkIcon(file)
                MimeTypes.isPdf(mimeType) -> decodePdfThumbnail(file)
                MimeTypes.isAudio(mimeType) -> decodeAudioArtwork(file)
                ThumbnailSupport.hasEmbeddedPreview(fileName) ->
                    EmbeddedPreview.extract(file, fileName)?.let(::decodeBytesThumbnail)
                else -> null
            }
        }.getOrNull()

    private fun decodePdfThumbnail(file: File): Bitmap? =
        ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY).use { descriptor ->
            PdfRenderer(descriptor).use { renderer ->
                if (renderer.pageCount <= 0) return null
                renderer.openPage(0).use { page ->
                    val scale = MAX_DIMENSION.toFloat() / maxOf(page.width, page.height, 1)
                    Bitmap.createBitmap(
                        (page.width * scale).toInt().coerceAtLeast(1),
                        (page.height * scale).toInt().coerceAtLeast(1),
                        Bitmap.Config.ARGB_8888
                    ).apply {
                        eraseColor(Color.WHITE)
                        page.render(this, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                    }
                }
            }
        }

    private fun decodeAudioArtwork(file: File): Bitmap? {
        val retriever = MediaMetadataRetriever()
        val picture = try {
            retriever.setDataSource(file.absolutePath)
            retriever.embeddedPicture
        } finally {
            retriever.release()
        }
        return picture?.let(::decodeBytesThumbnail)
    }

    private fun decodeBytesThumbnail(bytes: ByteArray, maxEdge: Int = MAX_DIMENSION): Bitmap? {
        if (bytes.isEmpty() || maxEdge <= 0) return null
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
        val sample = ThumbnailDecodeSizing.inSampleSize(bounds.outWidth, bounds.outHeight, maxEdge)
        val options = BitmapFactory.Options().apply { inSampleSize = sample }
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
            ?.let { scaledToFit(it, maxEdge) }
    }

    private fun decodeApkIcon(file: File): Bitmap? {
        val bitmapFromPm = runCatching {
            val pm = context.packageManager
            val info = pm.getPackageArchiveInfo(file.absolutePath, 0)
            val appInfo = info?.applicationInfo
            if (appInfo != null) {
                appInfo.sourceDir = file.absolutePath
                appInfo.publicSourceDir = file.absolutePath
                val drawable = appInfo.loadIcon(pm)
                if (drawable != null) {
                    return@runCatching drawableToBitmap(drawable)
                }
            }
            null
        }.getOrNull()

        if (bitmapFromPm != null) return bitmapFromPm

        val bytes = ApkIconExtractor.extractIconBytes(file) ?: return null
        return decodeBytesThumbnail(bytes)
    }

    private fun drawableToBitmap(drawable: Drawable): Bitmap {
        val sourceWidth = drawable.intrinsicWidth.takeIf { it > 0 } ?: MAX_DIMENSION
        val sourceHeight = drawable.intrinsicHeight.takeIf { it > 0 } ?: MAX_DIMENSION
        val scale = minOf(
            1f,
            MAX_DIMENSION.toFloat() / maxOf(sourceWidth, sourceHeight)
        )
        val width = (sourceWidth * scale).toInt().coerceAtLeast(1)
        val height = (sourceHeight * scale).toInt().coerceAtLeast(1)
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        drawable.setBounds(0, 0, canvas.width, canvas.height)
        drawable.draw(canvas)
        return bitmap
    }

    private fun decodeImageThumbnail(file: File): Bitmap? {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            return ThumbnailUtils.createImageThumbnail(
                file, Size(MAX_DIMENSION, MAX_DIMENSION), null
            )?.let(::scaledToFit)
        }
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(file.absolutePath, bounds)
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
        val sample = ThumbnailDecodeSizing.inSampleSize(
            bounds.outWidth, bounds.outHeight, MAX_DIMENSION
        )
        return BitmapFactory.decodeFile(
            file.absolutePath,
            BitmapFactory.Options().apply { inSampleSize = sample }
        )?.let(::scaledToFit)
    }

    private fun decodeVideoThumbnail(file: File): Bitmap? {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            return ThumbnailUtils.createVideoThumbnail(file, Size(MAX_DIMENSION, MAX_DIMENSION), null)
                ?.let(::scaledToFit)
        }
        val retriever = MediaMetadataRetriever()
        return try {
            retriever.setDataSource(file.absolutePath)
            boundedVideoFrame(retriever)
        } finally {
            retriever.release()
        }
    }

    private suspend fun fetchIconBytes(entity: FileEntity, iconFileId: String): ByteArray? {
        var readyPath: String? = null
        val rawRemoteFileId = iconFileId.substringBefore(":")
        runCatching {
            telegramClient.downloadDocument(rawRemoteFileId).collect { event ->
                if (event is TelegramDownloadEvent.Completed) {
                    readyPath = event.localPath
                }
            }
        }
        val path = readyPath ?: return null
        val rawBytes = runCatching { File(path).readBytes() }.getOrNull() ?: return null
        return if (entity.isEncrypted) {
            val key = wrappedKeyRepository.get(CryptoKeys.CONTENT) ?: return null
            runCatching { streamCrypto.decryptBytes(key, rawBytes) }.getOrNull()
        } else {
            rawBytes
        }
    }

    private suspend fun fetchRemoteThumbnail(entity: FileEntity): ByteArray? {
        val chatId = entity.chatId ?: return null
        val messageId = entity.messageId ?: return null
        if (MimeTypes.isText(entity.mimeType) &&
            !settingsRepository.preferences.first().linkPreviews
        ) return null
        return runCatching { telegramClient.fetchThumbnail(chatId, messageId) }.getOrNull()
    }

    private fun thumbnailKey(): ByteArray =
        wrappedKeyRepository.getOrCreate(CryptoKeys.THUMBNAIL)

    companion object {
        private const val TAG = "AndroidThumbnailStore"
        private const val LINK_NOTE_LIMIT = 8L * 1024
        private const val MAX_DIMENSION = 512
        private const val MAX_UNSCALED_VIDEO_PIXELS = 8_000_000L
        private const val JPEG_QUALITY = 82
        private const val TELEGRAM_EDGE = 320
        private const val TELEGRAM_MAX_BYTES = 200 * 1024
    }
}
