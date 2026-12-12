package test4

import java.io.File

/** Verbatim copy of DesktopDownloadWriter.directoryFor (zip source). */
fun directoryFor(base: File, folderPath: String?): File {
    val root = File(base, "TeleDrive")
    return folderPath
        ?.split('/')
        ?.filter { it.isNotBlank() }
        ?.fold(root) { parent, segment -> File(parent, sanitize(segment)) }
        ?: root
}

/** Verbatim copy of FileNameUtils.sanitize. */
fun sanitize(name: String): String {
    val invalid = Regex("[\\\\/:*?\"<>|\\x00-\\x1F]")
    return invalid.replace(name.trim(), "_").take(255).ifEmpty { "unnamed" }
}

fun main() {
    var fails = 0
    fun ck(n: String, c: Boolean, d: String = "") { if (c) println("PASS  $n  $d") else { fails++; println("FAIL  $n  $d") } }
    val base = File("/tmp/tx/dl").apply { deleteRecursively(); mkdirs() }

    println("===== A. folderPath from the drive tree -> disk path =====")
    val cases = listOf(
        "DCIM/Camera",
        "..",
        "../../..",
        "/etc",
        "a/../../b",
        "con/trailing. ",
        "C:",
        "x\u0000y",
        "normal/ deep / path "
    )
    for (c in cases) {
        val out = directoryFor(base, c)
        val inside = runCatching {
            val rootCanon = File(base, "TeleDrive").canonicalPath + File.separator
            out.canonicalPath.startsWith(rootCanon) || out.canonicalPath == File(base, "TeleDrive").canonicalPath
        }.getOrDefault(false)
        println("   '$c' -> '${out.path.replace(base.path, "<base>")}' insideRoot=$inside")
        ck("folder '$c' stays inside TeleDrive root", inside)
    }

    println("\n===== B. Filename sanitize on desktop + case-insensitive collisions =====")
    val names = listOf("Report.pdf", "report.PDF", "REPORT.pdf")
    val mapped = names.map { sanitize(it) }
    println("   $names -> $mapped  (NTFS/APFS are case-insensitive -> one overwrites another)")
    ck("sanitize does not make names collision-free on case-insensitive filesystems",
        mapped.map { it.lowercase() }.toSet().size == 1)

    println("\n===== C. 255-char limit in *bytes* (ext4) vs chars =====")
    val cjk = "文".repeat(255)          // 255 chars, 765 UTF-8 bytes
    val file = File(base, "TeleDrive").apply { mkdirs() }.resolve(cjk)
    val created = runCatching { file.writeText("x"); true }.getOrDefault(false)
    println("   255 CJK chars = ${cjk.toByteArray().size} UTF-8 bytes; file created=$created")
    println("   sanitize().take(255) counts CHARS, not bytes -> ${if (!created) "ENAMETOOLONG on ext4" else "ok on this fs"}")
    ck("sanitize limit is character-based (255 CJK = 765 bytes > ext4 255-byte limit)", cjk.toByteArray().size > 255)

    base.deleteRecursively()
    println("\n============ RESULT: failures=$fails ============")
}
