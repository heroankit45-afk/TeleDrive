package com.drdisagree.teledrive.core.files

import java.io.File

/** Finds an already-downloaded byte-identical copy without trusting the filename alone. */
object FileCopyFinder {

    fun find(directory: File, fileName: String, sizeBytes: Long, contentHash: String): String? =
        directory.listFiles().orEmpty()
            .asSequence()
            .filter { it.isFile && it.length() == sizeBytes && FileNameUtils.isCopyOf(it.name, fileName) }
            .sortedBy { it.name.length }
            .firstOrNull { Hashing.sha256(it)?.equals(contentHash, ignoreCase = true) == true }
            ?.absolutePath
}
