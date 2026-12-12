package com.drdisagree.teledrive.presentation.preview

import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import io.legere.pdfiumandroid.PdfDocument
import io.legere.pdfiumandroid.PdfiumCore
import io.legere.pdfiumandroid.api.PdfPasswordException
import java.io.Closeable
import java.io.File

/** Opened documents own their file descriptors; synchronization also protects close during render. */
internal sealed class PdfDocumentHandle : Closeable {
    private val lock = Any()
    private var closed = false

    abstract val pageCount: Int
    protected abstract fun closeDocument()

    fun <T> access(block: () -> T): T = synchronized(lock) {
        check(!closed) { "PDF is closed" }
        block()
    }

    override fun close() = synchronized(lock) {
        if (!closed) {
            closed = true
            closeDocument()
        }
    }

    class Platform(val renderer: PdfRenderer) : PdfDocumentHandle() {
        override val pageCount: Int = renderer.pageCount
        override fun closeDocument() = renderer.close()
    }

    class Protected(val document: PdfDocument) : PdfDocumentHandle() {
        override val pageCount: Int = document.getPageCount()
        override fun closeDocument() = document.close()
    }
}

internal sealed interface PdfOpenResult {
    data class Open(val handle: PdfDocumentHandle) : PdfOpenResult
    data object PasswordRequired : PdfOpenResult
    data object Failed : PdfOpenResult
}

/** Password is passed directly to the local PDF engine and is never saved or logged. */
internal fun openPdfDocument(path: String, password: String? = null): PdfOpenResult {
    if (password == null) {
        val platform = runCatching {
            val descriptor = ParcelFileDescriptor.open(File(path), ParcelFileDescriptor.MODE_READ_ONLY)
            try {
                PdfDocumentHandle.Platform(PdfRenderer(descriptor))
            } catch (failure: Exception) {
                descriptor.close()
                throw failure
            }
        }.getOrNull()
        if (platform != null) return PdfOpenResult.Open(platform)
    }

    return try {
        val descriptor = ParcelFileDescriptor.open(File(path), ParcelFileDescriptor.MODE_READ_ONLY)
        try {
            val document = PdfiumCore().newDocument(descriptor, password)
            try {
                PdfOpenResult.Open(PdfDocumentHandle.Protected(document))
            } catch (failure: Exception) {
                document.close()
                throw failure
            }
        } catch (failure: Exception) {
            // The PDFium document owns the descriptor only after successful opening.
            runCatching { descriptor.close() }
            throw failure
        }
    } catch (_: PdfPasswordException) {
        PdfOpenResult.PasswordRequired
    } catch (_: Exception) {
        PdfOpenResult.Failed
    }
}
