package test

import com.drdisagree.teledrive.core.crypto.*
import com.drdisagree.teledrive.core.files.FileNameUtils
import com.drdisagree.teledrive.core.files.MimeTypes
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream
import java.nio.ByteBuffer
import java.security.MessageDigest
import java.security.SecureRandom

var failures = 0
var checks = 0

fun check(name: String, cond: Boolean, detail: String = "") {
    checks++
    if (cond) println("PASS  $name${if (detail.isNotEmpty()) "  [$detail]" else ""}")
    else { failures++; println("FAIL  $name  ($detail)") }
}

fun header(s: String) = println("\n===== $s =====")

// ---------- ASCII folding (port of the app's Unicode-normalizing sanitize intent) ----------
fun foldToAscii(s: String): String {
    val decomposed = java.text.Normalizer.normalize(s, java.text.Normalizer.Form.NFD)
    return decomposed.filter { it.code < 128 }
}

fun main() {
    header("TEST 1: FileNameUtils.sanitize vs path traversal")
    val evil = listOf(
        "../../../../etc/passwd",
        "..\\..\\..\\Windows\\System32\\drivers\\etc\\hosts",
        "/data/data/com.drdisagree.teledrive/files/keys/content.bin",
        "....//....//x",
        "..%2f..%2fetc",
        "name\u0000.bin",
        "a\r\nContent-Length: 0",
        "con",
        "safe.txt"
    )
    for (e in evil) {
        val out = FileNameUtils.sanitize(e)
        val hasSep = out.contains('/') || out.contains('\\')
        val resolvesParent = File(out).name != out
        check("sanitize('${e.take(40)}') -> '$out' no-separator=$hasSep resolvesAsChild=${!resolvesParent}", !hasSep && !resolvesParent)
    }

    header("TEST 2: Unicode look-alike dot-dot (sanitize does NOT normalize)")
    val rtl = "\u202Egnp.exe"                     // RTL override
    val dots = "..%EF%BC%8F"                      // fullwidth solidus as text
    val fullwidthSol = "..／..／etc/passwd"        // U+FF0F fullwidth solidus
    val zeroWidth = "..\u200B/..\u200B/etc"
    val overlong = "ＡＰＫ.apk"
    for (s in listOf(rtl, dots, fullwidthSol, zeroWidth, overlong)) {
        val out = FileNameUtils.sanitize(s)
        val ascii = foldToAscii(out)
        println("   sanitize('${s.map { if (it.code in 32..126) it else '\\'+it.code.toString(16) }.joinToString("")}') -> '${out.map { if (it.code in 32..126) it else '\\'+it.code.toString(16) }.joinToString("")}'")
        check("non-ASCII visible chars preserved by sanitize (expected: preserved)", out.any { it.code > 126 })
    }
    check("RTL override char survives sanitize (spoofing risk)", FileNameUtils.sanitize(rtl).contains('\u202E'))
    check("zero-width space survives sanitize", FileNameUtils.sanitize(zeroWidth).contains('\u200B'))
    check("fullwidth solidus survives sanitize (not a path separator on Linux)", FileNameUtils.sanitize(fullwidthSol).contains('／'))

    header("TEST 3: sanitize reserved Windows device names / trailing dots (desktop)")
    val win = listOf("CON", "NUL.txt", "COM1", "AUX", "LPT1.tar.gz", "trailing. ", " ends-with-space", "dir.")
    for (w in win) {
        val out = FileNameUtils.sanitize(w)
        val reserved = File(out).name.lowercase().substringBefore('.') in
            setOf("con","prn","aux","nul","com1","com2","com3","com4","com5","com6","com7","com8","com9","lpt1","lpt2","lpt3","lpt4","lpt5","lpt6","lpt7","lpt8","lpt9")
        val trailingDotSpace = out.endsWith('.') || out.endsWith(' ')
        println("   sanitize('$w') -> '$out'  reservedName=$reserved trailingDotSpace=$trailingDotSpace")
    }

    header("TEST 4: sanitize length overflow / truncation mid-codepoint")
    val long = "x".repeat(300) + ".apk"
    val longOut = FileNameUtils.sanitize(long)
    check("length 300 -> ${longOut.length} (<=255)", longOut.length <= 255)
    val emoji = "😀".repeat(200) + ".apk"     // 200 * surrogate pairs
    val emojiOut = FileNameUtils.sanitize(emoji)
    check("emoji truncation does not end in lone surrogate", emojiOut.isNotEmpty() && !Character.isHighSurrogate(emojiOut.last()))
    println("   emoji out length chars=${emojiOut.length} bytes=${emojiOut.toByteArray(Charsets.UTF_8).size}")

    header("TEST 5: uniqueName unbounded loop / 255 check")
    // name at length cap with extension: "x"*251 + ".apk" -> " (1)" pushes over 255
    val capped = "x".repeat(251) + ".apk"
    var calls = 0
    val generated = FileNameUtils.uniqueName(capped) { calls++; calls < 3 }
    check("uniqueName keeps result <=255 when base is at cap", generated.length <= 255, "len=${generated.length} -> $generated")
    val dirCount = Int.MAX_VALUE
    val many = FileNameUtils.uniqueName("a.txt") { it == "a.txt" || it == "a (1).txt" }
    check("uniqueName produces a (2).txt", many == "a (2).txt", many)
    val withSlash = FileNameUtils.uniqueName("sub/dir/x.txt") { false }
    check("uniqueName on unsanitized name with '/' returns raw", withSlash == "sub/dir/x.txt", withSlash)

    header("TEST 6: StreamCrypto round-trip + seek arithmetic + tampering")
    val crypto = StreamCrypto()
    val key = ByteArray(32).also { SecureRandom().nextBytes(it) }

    fun rnd(n: Int) = ByteArray(n).also { SecureRandom().nextBytes(it) }

    for (size in listOf(0, 1, StreamCrypto.CHUNK_SIZE - 1, StreamCrypto.CHUNK_SIZE, StreamCrypto.CHUNK_SIZE + 1, StreamCrypto.CHUNK_SIZE * 3 + 17)) {
        val plain = rnd(size)
        val out = ByteArrayOutputStream()
        crypto.encryptStream(key, ByteArrayInputStream(plain), out)
        val sealed = out.toByteArray()
        val back = ByteArrayOutputStream()
        crypto.decryptStream(key, ByteArrayInputStream(sealed), back)
        check("round-trip size=$size", back.toByteArray().contentEquals(plain), "sealed=${sealed.size} predicted=${crypto.storedSize(size.toLong())}")
        check("storedSize matches actual size=$size", crypto.storedSize(size.toLong()) == sealed.size.toLong(), "pred=${crypto.storedSize(size.toLong())} actual=${sealed.size}")
        // tamper tag
        val tampered = sealed.copyOf().also { it[it.size - 1] = (it[it.size - 1].toInt() xor 1).toByte() }
        val t = runCatching { crypto.decryptStream(key, ByteArrayInputStream(tampered), ByteArrayOutputStream()) }
        check("tag tamper rejected size=$size", t.isFailure, t.exceptionOrNull()?.javaClass?.simpleName ?: "no error")
        // truncation
        if (sealed.size > 10) {
            val trunc = sealed.copyOf(sealed.size - 5)
            val tr = runCatching { crypto.decryptStream(key, ByteArrayInputStream(trunc), ByteArrayOutputStream()) }
            check("truncation rejected size=$size", tr.isFailure)
        }
        // appended garbage
        val appended = sealed + byteArrayOf(1, 2, 3)
        val ap = runCatching { crypto.decryptStream(key, ByteArrayInputStream(appended), ByteArrayOutputStream()) }
        check("trailing garbage rejected size=$size", ap.isFailure)
        // wrong key
        val wk = runCatching { crypto.decryptStream(ByteArray(32), ByteArrayInputStream(sealed), ByteArrayOutputStream()) }
        check("wrong key rejected size=$size", wk.isFailure)
    }

    header("TEST 7: Frame seek arithmetic (random access)")
    val big = rnd(StreamCrypto.CHUNK_SIZE * 2 + 1234)
    val out = ByteArrayOutputStream(); crypto.encryptStream(key, ByteArrayInputStream(big), out)
    val sealed = out.toByteArray()
    val salt = crypto.saltOf(sealed.copyOf(crypto.headerSize()))
    for (chunk in 0 until 3) {
        val start = crypto.frameStart(chunk).toInt()
        val frameLen = crypto.frameStoredSize(if (chunk < 2) StreamCrypto.CHUNK_SIZE else 1234)
        val frame = sealed.copyOfRange(start, start + frameLen)
        val plain = crypto.decryptFrame(key, salt, chunk, frame)
        val expected = big.copyOfRange(chunk * StreamCrypto.CHUNK_SIZE, minOf(big.size, (chunk + 1) * StreamCrypto.CHUNK_SIZE))
        check("frame $chunk decrypt matches", plain.contentEquals(expected))
    }
    // negative frame index from negative offset
    check("frameIndexOf(negative offset) = ${crypto.frameIndexOf(-1L)} (no crash)", true)

    header("TEST 8: KeyBackupCodec")
    val codec = KeyBackupCodec(PassphraseKdf(), crypto)
    val contentKey = rnd(32)
    val blob = codec.encode(contentKey, "correct horse".toCharArray(), "my hint \u4f60\u597d")
    check("key backup round-trip", codec.decode(blob, "correct horse".toCharArray())?.contentEquals(contentKey) == true)
    check("wrong passphrase rejected", codec.decode(blob, "wrong".toCharArray()) == null)
    check("hint round-trip", codec.readInfo(blob)?.hint == "my hint \u4f60\u597d", codec.readInfo(blob)?.hint ?: "null")

    // Negative hint length: header 4+1+4+16 = 25, then short=-1 (0xFFFF)
    val negativeHint = blob.copyOf(25 + 2 + blob.size - (25 + 2))
    ByteBuffer.wrap(negativeHint).putShort(25, (-1).toShort())
    val neg = runCatching { codec.readInfo(negativeHint) }
    check("negative hint length handled (no crash)", neg.isSuccess, "result=${neg.getOrNull()?.hint}")

    // Huge positive hint length within validation (<= 512) but > blob
    val bigHint = blob.copyOf()
    ByteBuffer.wrap(bigHint).putShort(25, 500)
    val bh = runCatching { codec.readInfo(bigHint) }
    check("hint length beyond blob handled", bh.isSuccess, "result=${bh.getOrNull()?.hint}")

    // Iterations = 10_000_000 (max allowed) -> timing check for DoS
    val slow = blob.copyOf()
    ByteBuffer.wrap(slow).putInt(5, 10_000_000)
    val t0 = System.nanoTime()
    val slowResult = codec.decode(slow, "correct horse".toCharArray())
    val elapsedMs = (System.nanoTime() - t0) / 1_000_000
    check("attacker-set PBKDF2 iteration cap is slow but bounded (${elapsedMs}ms, >200ms means DoS vector)", slowResult == null && elapsedMs < 60_000, "${elapsedMs}ms")

    // Truncated after header with 0 iterations
    val zeroIter = blob.copyOf()
    ByteBuffer.wrap(zeroIter).putInt(5, 0)
    check("iterations=0 rejected", codec.decode(zeroIter, "correct horse".toCharArray()) == null)

    // Empty array
    check("empty blob rejected", codec.decode(ByteArray(0), "x".toCharArray()) == null)
    check("readInfo(empty) null", codec.readInfo(ByteArray(0)) == null)
    check("tiny blob (3 bytes) rejected", codec.decode(ByteArray(3), "x".toCharArray()) == null)

    header("TEST 9: MimeTypes")
    check("apk detected by name", MimeTypes.isApk("application/octet-stream", "Setup.APK"))
    check("apk detected by mime", MimeTypes.isApk("application/vnd.android.package-archive", "x.bin"))
    check("upper-case extension", MimeTypes.fromFileName("IMG.JPG") == "image/jpeg" || MimeTypes.fromFileName("IMG.JPG") != MimeTypes.GENERIC, MimeTypes.fromFileName("IMG.JPG"))
    check("no extension -> generic", MimeTypes.fromFileName("README") == MimeTypes.GENERIC)
    header("TEST 10: HTML/SVG filename preview injection")
    check("svg is image/*", MimeTypes.isImage(MimeTypes.fromFileName("evil.svg")))

    println("\n================ RESULT: $checks checks, $failures failures ================")
    if (failures > 0) kotlin.system.exitProcess(1)
}
