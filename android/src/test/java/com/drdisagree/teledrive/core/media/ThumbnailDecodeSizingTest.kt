package com.drdisagree.teledrive.core.media

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ThumbnailDecodeSizingTest {

    @Test
    fun `small image decodes without sampling`() {
        assertEquals(1, ThumbnailDecodeSizing.inSampleSize(512, 384, 512))
    }

    @Test
    fun `large landscape image is sampled to bounded intermediate dimensions`() {
        val width = 12_000
        val height = 8_000
        val edge = 512

        val sample = ThumbnailDecodeSizing.inSampleSize(width, height, edge)

        assertTrue(sample > 1)
        assertEquals(0, sample and (sample - 1))
        assertTrue(width / sample <= edge * 2)
        assertTrue(height / sample <= edge * 2)
    }

    @Test
    fun `huge dimensions do not overflow sample calculation`() {
        val sample = ThumbnailDecodeSizing.inSampleSize(Int.MAX_VALUE, Int.MAX_VALUE, 512)

        assertTrue(sample > 1)
        assertEquals(0, sample and (sample - 1))
        assertTrue(Int.MAX_VALUE.toLong() / sample <= 1024L)
    }

    @Test
    fun `invalid bounds safely use no sampling`() {
        assertEquals(1, ThumbnailDecodeSizing.inSampleSize(0, -1, 512))
    }
}
