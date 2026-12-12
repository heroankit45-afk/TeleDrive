package test3

import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

/**
 * Faithful executable model of the range parser in BOTH stream servers
 * (LocalStreamServer.parseRange and MediaStreamServer.parseRange, zip source, identical logic).
 */
object RangeParser {
    const val PREFIX = "bytes="
    fun parseRange(header: String?, size: Long): LongRange? {
        val spec = header?.trim()?.takeIf { it.startsWith(PREFIX) }
            ?.removePrefix(PREFIX)?.substringBefore(',')?.trim()
            ?: return null
        val dash = spec.indexOf('-')
        if (dash < 0 || size <= 0) return null
        val startText = spec.take(dash)
        val endText = spec.substring(dash + 1)
        if (startText.isEmpty()) {
            val suffix = endText.toLongOrNull() ?: return null
            return (size - suffix).coerceAtLeast(0)..(size - 1)
        }
        val start = startText.toLongOrNull() ?: return null
        val end = endText.toLongOrNull()?.coerceAtMost(size - 1) ?: (size - 1)
        return if (start > end) null else start..end
    }
}

fun main() {
    var fails = 0
    fun ck(n: String, c: Boolean, d: String = "") { if (c) println("PASS  $n  $d") else { fails++; println("FAIL  $n  $d  $d") } }

    println("===== A. parseRange: negative / overflow / suffix handling =====")
    val size = 1000L
    val cases = listOf(
        "bytes=0-499" to (0L..499L),
        "bytes=500-" to (500L..999L),
        "bytes=-200" to (800L..999L),
        "bytes=-0" to (1000L..999L),          // <-- inverted range
        "bytes=0--1" to null,
        "bytes=-999999999" to (0L..999L),
        "bytes=99999999999999999999-" to null,
        "bytes=-9223372036854775808" to null,
        "bytes=0-9223372036854775807" to (0L..999L),
        "bytes=bytes=0-10" to null,
        "bytes=" to null,
        "bytes=--" to null
    )
    for ((h, expected) in cases) {
        val got = RangeParser.parseRange(h, size)
        val gotDesc = got?.let { "${it.first}..${it.last}" } ?: "null"
        val ok = if (expected == null) got == null else got?.first == expected.first && got?.last == expected.last
        println("   $h -> $gotDesc  (expected ${expected?.let { "${it.first}..${it.last}" } ?: "null"})")
        ck("range $h", ok)
    }
    // FIXED: "bytes=-0" returns 1000..999 (first > last). Show what the server does with it.
    val inverted = RangeParser.parseRange("bytes=-0", size)!!
    val length = inverted.last - inverted.first + 1
    println("   bytes=-0 -> Content-Range: bytes ${inverted.first}-${inverted.last}/$size  (Content-Length ${length})")
    ck("inverted range produces a NEGATIVE Content-Length in the server", length < 0, "length=$length")
    // Byte arithmetic in the response loop with the inverted range
    val start = inverted.first; val end = inverted.last
    val chunkCount = ((end - start + 1).coerceAtLeast(0) / (256 * 1024)) + 1
    println("   write loop iterations for inverted range: $chunkCount (position=$start <= end=$end is false, so 0 bytes)")

    println("\n===== B. HTTP server behaviour with raw socket: HEAD/GET, 416, keep-alive =====")
    // Real mini-server replicating LocalStreamServer's writeHead + respond contract
    val payload = ByteArray(5_000_000) { (it % 251).toByte() }
    val tmp = File("/tmp/tx/stream.bin").apply { writeBytes(payload) }
    var served = 0
    val listener = java.net.ServerSocket(0, 16, java.net.InetAddress.getByName("127.0.0.1"))
    val t = Thread {
        while (!listener.isClosed) {
            val s = runCatching { listener.accept() }.getOrNull() ?: break
            Thread {
                s.use { sock ->
                    val input = sock.getInputStream().bufferedReader()
                    val output = sock.getOutputStream().buffered()
                    val line = input.readLine() ?: return@use
                    val parts = line.split(" ")
                    if (parts.size < 2) return@use
                    var rangeHeader: String? = null
                    while (true) { val l = input.readLine() ?: break; if (l.isEmpty()) break; if (l.lowercase().startsWith("range:")) rangeHeader = l.substringAfter(':').trim() }
                    val range = RangeParser.parseRange(rangeHeader, payload.size.toLong())
                    if (rangeHeader != null && range == null) {
                        output.write("HTTP/1.1 416 Range Not Satisfiable\r\nContent-Range: bytes */${payload.size}\r\nContent-Length: 0\r\nConnection: close\r\n\r\n".toByteArray())
                        output.flush(); return@use
                    }
                    val start: Long = range?.first ?: 0L
                    val end: Long = range?.last ?: (payload.size.toLong() - 1)
                    output.write(("HTTP/1.1 " + (if (range != null) "206 Partial Content" else "200 OK") + "\r\nContent-Type: application/octet-stream\r\nAccept-Ranges: bytes\r\nContent-Length: " + (end - start + 1) + "\r\n" +
                        (if (range != null) "Content-Range: bytes $start-$end/${payload.size}\r\n" else "") + "Connection: close\r\n\r\n").toByteArray())
                    if (parts[0] != "HEAD") { output.write(payload, start.toInt(), (end - start + 1).toInt()); served++ }
                    output.flush()
                }
            }.start()
        }
    }.apply { isDaemon = true; start() }
    val port = listener.localPort

    fun req(method: String, headers: Map<String, String> = emptyMap()): Triple<Int, Map<String, String>, Int> {
        val url = URL("http://127.0.0.1:$port/x")
        val c = (url.openConnection() as HttpURLConnection).apply {
            requestMethod = method
            headers.forEach { (k, v) -> setRequestProperty(k, v) }
            connectTimeout = 5000; readTimeout = 10000
            instanceFollowRedirects = false
        }
        val code = runCatching { c.responseCode }.getOrElse { -1 }
        val len = c.contentLength
        val h: Map<String, String> = c.headerFields.filterKeys { it != null }.mapKeys { it.key.lowercase() }.mapValues { it.value.firstOrNull() ?: "" }
        return Triple(code, h, len)
    }

    val (code0, h0, len0) = req("HEAD")
    println("   HEAD -> $code0 len=${h0["content-length"]} size=${h0["accept-ranges"]}")
    ck("HEAD reports full length", code0 == 200 && h0["content-length"] == "5000000")
    val (code1, h1, _) = req("GET", mapOf("Range" to "bytes=0-99"))
    println("   GET range 0-99 -> $code1 content-range=${h1["content-range"]}")
    ck("206 with Content-Range", code1 == 206 && h1["content-range"] == "bytes 0-99/5000000")
    val (code2, _, _) = req("GET", mapOf("Range" to "bytes=-0"))
    println("   GET 'bytes=-0' -> $code2 (server writes 'Content-Length: -1000001'?) -- raw header not parsed by HttpURLConnection")
    ck("inverted range slips past the 416 guard (parseRange != null)", code2 == 206, "code=$code2")

    // Multi-range header: only first range served, no multipart -> client must not send it
    val (code3, h3, _) = req("GET", mapOf("Range" to "bytes=0-9,20-29"))
    println("   GET two ranges -> $code3 content-range=${h3["content-range"]} (server ignores 2nd range silently)")
    ck("multi-range silently truncated to first range", code3 == 206 && h3["content-range"] == "bytes 0-9/5000000")

    listener.close(); tmp.delete()

    println("\n===== C. FilePartialDownload token poisoning =====")
    // Verbatim model: token = transfer.localPath (DB), used directly as the file to resume into.
    fun openToken(token: String?): File? {
        token?.let(::File)?.takeIf { it.isFile && it.name.endsWith(".part") }?.let { return it }
        return null
    }
    val victim = File("/tmp/tx/important.part").apply { writeText("PRECIOUS DATA") }
    val resumed = openToken(victim.absolutePath)
    println("   token='${victim.absolutePath}' -> resumed file: $resumed (no directory confinement!)")
    ck("any '*.part' path on disk is accepted as a resume target", resumed == victim)
    ck("token outside the TeleDrive download dir is not rejected",
        resumed?.absolutePath?.contains("/tmp/tx/") == true)
    victim.delete()

    println("\n============ RESULT: failures=$fails ============")
}
