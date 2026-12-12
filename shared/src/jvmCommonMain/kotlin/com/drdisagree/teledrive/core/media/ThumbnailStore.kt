package com.drdisagree.teledrive.core.media

import java.io.File

interface ThumbnailStore {

    suspend fun thumbnailBytes(fileId: String): ByteArray?

    suspend fun uploadThumbnailFile(fileId: String): File?

    /**
     * Small JPEG (320 px, <=200 KB) sent inline with the document so Telegram shows a preview.
     * Encrypted uploads need it too: the bytes are the already-encrypted thumbnail.
     */
    suspend fun telegramThumbnailFile(fileId: String): File?

    suspend fun storeFromDecrypted(fileId: String, plain: File)

    suspend fun storeFromDecryptedBytes(fileId: String, bytes: ByteArray) {}

    suspend fun storeFromStream(fileId: String, parts: List<MediaPart>, encrypted: Boolean)
}
