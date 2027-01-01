package com.mehedisajib.t500eq

import android.media.audiofx.Equalizer
import kotlin.math.ln

/**
 * Controls Android's platform Equalizer for a music player's audio session.
 * It only affects the supplied session; it does not capture or modify all device audio.
 */
class AndroidSessionEqualizer {
    private var effect: Equalizer? = null

    val isAttached: Boolean
        get() = effect != null

    fun attach(audioSessionId: Int): Result<Int> = runCatching {
        require(audioSessionId > 0) { "Invalid audio session" }
        release()
        val created = Equalizer(0, audioSessionId)
        created.enabled = true
        effect = created
        created.numberOfBands.toInt()
    }

    fun applyGains(gainsDb: List<Float>): Result<Unit> = runCatching {
        val eq = checkNotNull(effect) { "No compatible music-player audio session is connected" }
        require(gainsDb.size == 10) { "Exactly 10 EQ values are required" }
        val range = eq.bandLevelRange
        val minMb = range[0].toInt()
        val maxMb = range[1].toInt()
        val centers = (0 until eq.numberOfBands.toInt()).map { band ->
            eq.getCenterFreq(band.toShort()).coerceAtLeast(1).toDouble()
        }
        centers.forEachIndexed { index, centerMilliHz ->
            val gainDb = interpolateLogFrequency(gainsDb, centerMilliHz / 1000.0)
            val millibels = (gainDb * 100f).toInt().coerceIn(minMb, maxMb)
            eq.setBandLevel(index.toShort(), millibels.toShort())
        }
        eq.enabled = true
    }

    fun release() {
        runCatching { effect?.release() }
        effect = null
    }

    private fun interpolateLogFrequency(gains: List<Float>, frequencyHz: Double): Float {
        val centers = doubleArrayOf(31.0, 62.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0)
        val f = frequencyHz.coerceIn(centers.first(), centers.last())
        val upper = centers.indexOfFirst { it >= f }.let { if (it < 0) 9 else it }
        if (upper == 0) return gains[0].coerceIn(-12f, 12f)
        val lower = upper - 1
        val position = ((ln(f) - ln(centers[lower])) / (ln(centers[upper]) - ln(centers[lower]))).toFloat()
        return (gains[lower] + (gains[upper] - gains[lower]) * position).coerceIn(-12f, 12f)
    }
}
