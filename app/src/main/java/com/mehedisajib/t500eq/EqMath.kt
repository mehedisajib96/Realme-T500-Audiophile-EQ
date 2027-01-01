package com.mehedisajib.t500eq

import kotlin.math.max

/**
 * Gain-staging helpers only. These functions do not process audio samples.
 */
object EqMath {
    const val MIN_BAND_GAIN_DB = -12f
    const val MAX_BAND_GAIN_DB = 12f

    fun sanitizeBandGain(gainDb: Float): Float {
        require(gainDb.isFinite()) { "Band gain must be finite" }
        return gainDb.coerceIn(MIN_BAND_GAIN_DB, MAX_BAND_GAIN_DB)
    }

    /**
     * Conservative suggested preamp: offsets the highest positive band boost
     * and reserves additional headroom. This is not a mathematical guarantee
     * against clipping in every downstream audio path.
     */
    fun suggestedPreampDb(gainsDb: List<Float>, headroomDb: Float = 1f): Float {
        require(headroomDb.isFinite() && headroomDb >= 0f)
        val largestBoost = gainsDb.map(::sanitizeBandGain).maxOrNull() ?: 0f
        return -max(0f, largestBoost) - headroomDb
    }
}
