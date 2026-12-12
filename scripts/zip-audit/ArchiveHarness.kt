package test

import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream

// --- Verbatim copy of ApkIconExtractor.zipEntryIconBytes (zip source, shared/src/jvmCommonMain) ---
object ApkIconExtractorCopy {
    fun extract(file: File): ByteArray? = runCatching {
        ZipFile(file).use { zip ->
            var bestEntry: ZipEntry? = null
            var maxScore = -1L
            val entries = zip.entries()
            while (entries.hasMoreElements()) {
                val entry = entries.nextElement()
                val name = entry.name.lowercase()
                val isImage = name.endsWith(".png") || name.endsWith(".webp") ||
                        name.endsWith(".jpg") || name.endsWith(".jpeg")
                if (!isImage) continue
                val priority = when {
                    name.contains("ic_launcher") -> 100
                    name.contains("app_icon") -> 50
                    name.contains("icon") -> 20
                    name.contains("res/mipmap") || name.contains("res/drawable") -> 10
                    else -> 1
                }
                val score = priority * 1_000_000L + entry.size
                if (score > maxScore) { maxScore = score; bestEntry = entry }
            }
            bestEntry?.let { entry -> zip.getInputStream(entry).use { it.readBytes() } }
        }
    }.getOrNull()
}

fun main() {
    var fails = 0
    fun ck(n: String, c: Boolean, d: String = "") { if (c) println("PASS  $n  $d") else { fails++; println("FAIL  $n  $d") } }

    println("===== A. 'ZIP bomb' via APK icon extraction (unbounded readBytes) =====")
    val f = File("/tmp/tx/bomb.apk")
    ZipOutputStream(f.outputStream().buffered()).use { zip ->
        zip.putNextEntry(ZipEntry("res/mipmap-xxxhdpi/ic_launcher.png"))
        val chunk = ByteArray(1 shl 20)
        repeat(20) { zip.write(chunk) }        // 20 MiB of zeroes -> compresses to ~20 KiB
        zip.closeEntry()
    }
    println("   on disk: ${f.length()} bytes (compressed), declared entry: 20971520 bytes")
    val t0 = System.nanoTime()
    val icon = ApkIconExtractorCopy.extract(f)
    val ms = (System.nanoTime() - t0) / 1_000_000
    println("   extractor materialised ${icon?.size} bytes in ${ms} ms, no size cap")
    ck("whole declared entry (20 MiB) is allocated in RAM from a ~20 KiB file",
        icon != null && icon!!.size == 20 shl 20, "ratio≈${20971520 / maxOf(1, f.length())}x")
    f.delete()

    println("\n===== B. Hostile ZIP names are trusted by the UI tree (java.util.zip view) =====")
    val trav = File("/tmp/tx/trav.zip")
    ZipOutputStream(trav.outputStream()).use { zip ->
        for (name in listOf("../../../../etc/passwd", "/abs/root.txt", "C:\\\\Windows\\\\x.dll",
                            "a/../b.txt", "con", "x".repeat(60_000) + ".txt")) {
            zip.putNextEntry(ZipEntry(name)); zip.write("x".toByteArray()); zip.closeEntry()
        }
    }
    ZipFile(trav).use { z ->
        val names = z.entries().toList().map { it.name }
        println("   entries: ${names.map { it.take(24) }}")
        ck("absolute + ../ names survive to the archive tree builder", names.any { it.startsWith("/") } && names.any { it.contains("../") })
        ck("60000-char entry name accepted", names.any { it.length > 50_000 })
    }

    println("\n===== C. Node explosion from a tiny hostile name =====")
    val huge = "a/".repeat(500_000) + "leaf"
    println("   split('/') on a 1 MB entry name -> ${huge.split("/").size} segments for ONE entry")

    println("\n===== D. Recursive flattenArchive depth =====")
    fun depth(d: Int): Int = if (d == 0) 0 else 1 + depth(d - 1)
    val deep = runCatching { depth(200_000) }
    ck("recursive tree walk segfaults the JVM stack at ~100k depth",
        deep.isFailure, deep.exceptionOrNull()?.javaClass?.simpleName ?: "ok")

    trav.delete()
    println("\n============ RESULT: failures=$fails ============")
}
