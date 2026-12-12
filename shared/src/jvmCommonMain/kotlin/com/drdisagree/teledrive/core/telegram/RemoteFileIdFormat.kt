package com.drdisagree.teledrive.core.telegram

import java.util.Base64

/**
 * A `remoteFileId` is a TDLib blob whose last byte is the id format version. Two client versions
 * write incompatible blobs, so a stored id may be unusable after the app updates: comparing the
 * version lets sync keep a stale id only when the format still matches.
 */
object RemoteFileIdFormat {

    fun version(remoteFileId: String): Int? = runCatching {
        Base64.getUrlDecoder().decode(remoteFileId).lastOrNull()?.toInt()?.and(0xFF)
    }.getOrNull()

    fun sameFormat(first: String?, second: String?): Boolean =
        first != null && second != null && version(first) == version(second)
}
