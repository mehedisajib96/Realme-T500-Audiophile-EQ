package com.mehedisajib.t500eq

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin

/**
 * Stateful peaking-EQ biquad based on the Audio EQ Cookbook (RBJ).
 *
 * Create one instance per audio channel. This class processes samples only;
 * it is not yet connected to Android's playback/audio-session pipeline.
 */
class PeakingEqFilter(
    sampleRateHz: Float,
    centerFrequencyHz: Float,
    q: Float,
    gainDb: Float
) {
    private val b0: Float
    private val b1: Float
    private val b2: Float
    private val a1: Float
    private val a2: Float

    private var z1 = 0f
    private var z2 = 0f

    init {
        require(sampleRateHz.isFinite() && sampleRateHz > 0f)
        require(centerFrequencyHz.isFinite() && centerFrequencyHz > 0f &&
            centerFrequencyHz < sampleRateHz / 2f) {
            "Center frequency must be below Nyquist"
        }
        require(q.isFinite() && q > 0f)
        require(gainDb.isFinite() && gainDb in -24f..24f)

        val omega = (2.0 * PI * centerFrequencyHz / sampleRateHz).toFloat()
        val alpha = (sin(omega.toDouble()) / (2.0 * q)).toFloat()
        val a = 10.0.pow((gainDb / 40.0).toDouble()).toFloat()
        val cosOmega = cos(omega.toDouble()).toFloat()

        val rawB0 = 1f + alpha * a
        val rawB1 = -2f * cosOmega
        val rawB2 = 1f - alpha * a
        val rawA0 = 1f + alpha / a
        val rawA1 = -2f * cosOmega
        val rawA2 = 1f - alpha / a

        b0 = rawB0 / rawA0
        b1 = rawB1 / rawA0
        b2 = rawB2 / rawA0
        a1 = rawA1 / rawA0
        a2 = rawA2 / rawA0
    }

    /** Process one PCM sample. Use a separate filter instance for each channel. */
    fun processSample(input: Float): Float {
        require(input.isFinite()) { "Input sample must be finite" }
        val output = b0 * input + z1
        z1 = b1 * input - a1 * output + z2
        z2 = b2 * input - a2 * output
        return output
    }

    /** Reset filter history, for example after a playback stream restart. */
    fun reset() {
        z1 = 0f
        z2 = 0f
    }
}
