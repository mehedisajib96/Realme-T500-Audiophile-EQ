package com.mehedisajib.t500eq

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PeakingEqFilterTest {
    @Test fun zeroDbFilterPassesSignalUnchanged() {
        val filter = PeakingEqFilter(48_000f, 1_000f, 1f, 0f)
        val input = floatArrayOf(0.1f, -0.2f, 0.3f, 0f, 0.7f)
        input.forEach { assertEquals(it, filter.processSample(it), 0.0001f) }
    }

    @Test fun resetClearsFilterHistory() {
        val filter = PeakingEqFilter(48_000f, 1_000f, 1f, 6f)
        filter.processSample(1f)
        filter.reset()
        val fresh = PeakingEqFilter(48_000f, 1_000f, 1f, 6f)
        assertEquals(fresh.processSample(0f), filter.processSample(0f), 0.000001f)
    }

    @Test fun outputRemainsFiniteForImpulse() {
        val filter = PeakingEqFilter(48_000f, 3_000f, 0.8f, 12f)
        val output = (0 until 10_000).map { filter.processSample(if (it == 0) 1f else 0f) }
        assertTrue(output.all(Float::isFinite))
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsFrequencyAtNyquist() {
        PeakingEqFilter(48_000f, 24_000f, 1f, 3f)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsNonFiniteGain() {
        PeakingEqFilter(48_000f, 1_000f, 1f, Float.NaN)
    }
}
