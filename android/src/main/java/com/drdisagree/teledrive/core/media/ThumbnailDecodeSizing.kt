package com.drdisagree.teledrive.core.media

/** Pure sizing policy shared by bitmap decoders and JVM unit tests. */
internal object ThumbnailDecodeSizing {

    /**
     * BitmapFactory expects a power-of-two sample size. Keep the decoded longest edge at no more
     * than twice the requested edge; the caller performs the final exact resize afterwards.
     */
    fun inSampleSize(width: Int, height: Int, maxEdge: Int): Int {
        require(maxEdge > 0) { "maxEdge must be positive" }
        if (width <= 0 || height <= 0) return 1

        val decodeEdgeLimit = maxEdge.toLong() * 2
        var sample = 1
        while (width.toLong() / sample > decodeEdgeLimit ||
            height.toLong() / sample > decodeEdgeLimit
        ) {
            sample *= 2
        }
        return sample
    }
}
