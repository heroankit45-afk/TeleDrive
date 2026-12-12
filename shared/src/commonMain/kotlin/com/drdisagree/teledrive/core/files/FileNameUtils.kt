package com.drdisagree.teledrive.core.files

object FileNameUtils {

    private val invalidChars = Regex("[\\\\/:*?\"<>|\\x00-\\x1F]")

    fun sanitize(name: String): String =
        invalidChars.replace(name.trim(), "_").take(255).ifEmpty { "unnamed" }

    /**
     * Trims [name] so that its UTF-8 form fits in [maxBytes], keeping the extension. Character
     * counts are not enough: 85 CJK characters already exceed the 255-byte file name limit.
     */
    fun fitBytes(name: String, maxBytes: Int): String {
        if (name.encodeToByteArray().size <= maxBytes) return name
        val ext = extensionOf(name)
        val suffix = if (ext.isNotEmpty() && ext.length <= MAX_KEPT_EXTENSION) ".$ext" else ""
        val base = if (suffix.isEmpty()) name else baseNameOf(name)
        val budget = maxBytes - suffix.encodeToByteArray().size
        val kept = StringBuilder()
        var used = 0
        var index = 0
        while (index < base.length) {
            val paired = base[index].code in HIGH_SURROGATE && index + 1 < base.length
            val end = if (paired) index + 2 else index + 1
            val bytes = base.substring(index, end).encodeToByteArray().size
            if (used + bytes > budget) break
            kept.append(base, index, end)
            used += bytes
            index = end
        }
        return kept.toString() + suffix
    }

    fun extensionOf(name: String): String = name.substringAfterLast('.', "")

    fun baseNameOf(name: String): String = name.substringBeforeLast('.', name)

    /** Produces "name (1).ext", "name (2).ext", ... until [exists] returns false. */
    fun uniqueName(desired: String, exists: (String) -> Boolean): String {
        if (!exists(desired)) return desired
        val base = baseNameOf(desired)
        val ext = extensionOf(desired)
        var index = 1
        while (true) {
            val candidate = if (ext.isEmpty()) "$base ($index)" else "$base ($index).$ext"
            if (!exists(candidate)) return candidate
            index++
        }
    }

    private const val MAX_KEPT_EXTENSION = 16
    private val HIGH_SURROGATE = 0xD800..0xDBFF
}
