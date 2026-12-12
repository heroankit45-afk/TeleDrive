package com.drdisagree.teledrive.core.files

import java.io.File
import java.nio.file.Files
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FileCopyFinderTest {

    @Test
    fun `finds a same-content numbered copy`() {
        val directory = Files.createTempDirectory("teledrive-copy-finder").toFile()
        try {
            val expected = "the same bytes".encodeToByteArray()
            File(directory, "photo (2).jpg").writeBytes(expected)
            File(directory, "photo (1).jpg").writeText("different bytes")

            assertEquals(
                File(directory, "photo (2).jpg").absolutePath,
                FileCopyFinder.find(
                    directory,
                    "photo.jpg",
                    expected.size.toLong(),
                    Hashing.sha256(expected.inputStream())!!
                )
            )
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun `does not reuse same name and size with a different hash`() {
        val directory = Files.createTempDirectory("teledrive-copy-finder").toFile()
        try {
            val bytes = "different".encodeToByteArray()
            File(directory, "report.pdf").writeBytes(bytes)

            assertNull(
                FileCopyFinder.find(
                    directory,
                    "report.pdf",
                    bytes.size.toLong(),
                    "not-the-content-hash"
                )
            )
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun `ignores files with a different size`() {
        val directory = Files.createTempDirectory("teledrive-copy-finder").toFile()
        try {
            val bytes = "short".encodeToByteArray()
            File(directory, "report.pdf").writeBytes(bytes)

            assertNull(
                FileCopyFinder.find(
                    directory,
                    "report.pdf",
                    (bytes.size + 1).toLong(),
                    Hashing.sha256(bytes.inputStream())!!
                )
            )
        } finally {
            directory.deleteRecursively()
        }
    }
}
