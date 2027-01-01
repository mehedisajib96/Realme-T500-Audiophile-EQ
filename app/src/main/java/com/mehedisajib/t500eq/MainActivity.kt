package com.mehedisajib.t500eq

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.audiofx.AudioEffect
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    private val sessionEqualizer = AndroidSessionEqualizer()
    private val audioStatus = mutableStateOf("Compatible music player session not detected. Keep this app open while starting playback.")
    private val latestGains = MutableList(10) { 0f }
    private var receiverRegistered = false

    private val sessionReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val sessionId = intent.getIntExtra(AudioEffect.EXTRA_AUDIO_SESSION, 0)
            when (intent.action) {
                AudioEffect.ACTION_OPEN_AUDIO_EFFECT_CONTROL_SESSION -> {
                    if (sessionId > 0) {
                        val result = sessionEqualizer.attach(sessionId)
                        result.onSuccess { bands ->
                            sessionEqualizer.applyGains(latestGains)
                            audioStatus.value = "Connected to compatible player session ($bands device bands). EQ is active for that session."
                        }.onFailure {
                            audioStatus.value = "Player session found, but Android rejected its EQ: ${it.message ?: "unsupported"}"
                        }
                    }
                }
                AudioEffect.ACTION_CLOSE_AUDIO_EFFECT_CONTROL_SESSION -> {
                    sessionEqualizer.release()
                    audioStatus.value = "Player session closed. Waiting for a compatible player."
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EqScreen(
                audioStatus = audioStatus.value,
                onGainsChanged = { gains ->
                    latestGains.indices.forEach { latestGains[it] = gains[it] }
                    sessionEqualizer.applyGains(gains).onFailure {
                        if (sessionEqualizer.isAttached) {
                            audioStatus.value = "EQ update failed: ${it.message ?: "audio effect error"}"
                        }
                    }
                }
            )
        }
    }

    override fun onStart() {
        super.onStart()
        if (!receiverRegistered) {
            val filter = IntentFilter().apply {
                addAction(AudioEffect.ACTION_OPEN_AUDIO_EFFECT_CONTROL_SESSION)
                addAction(AudioEffect.ACTION_CLOSE_AUDIO_EFFECT_CONTROL_SESSION)
            }
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(sessionReceiver, filter, Context.RECEIVER_EXPORTED)
            } else {
                @Suppress("DEPRECATION")
                registerReceiver(sessionReceiver, filter)
            }
            receiverRegistered = true
        }
    }

    override fun onStop() {
        if (receiverRegistered) {
            unregisterReceiver(sessionReceiver)
            receiverRegistered = false
        }
        sessionEqualizer.release()
        audioStatus.value = "EQ disconnected while app is in background. Reopen app to reconnect."
        super.onStop()
    }

    override fun onDestroy() {
        sessionEqualizer.release()
        super.onDestroy()
    }
}

@Composable
private fun EqScreen(
    audioStatus: String,
    onGainsChanged: (List<Float>) -> Unit
) {
    val frequencies = listOf("31 Hz", "62 Hz", "125 Hz", "250 Hz", "500 Hz", "1 kHz", "2 kHz", "4 kHz", "8 kHz", "16 kHz")
    val gains = remember { mutableStateListOf<Float>().apply { repeat(10) { add(0f) } } }
    val preamp = EqMath.suggestedPreampDb(gains)
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("T500 Audiophile EQ", style = MaterialTheme.typography.headlineMedium)
                Text("10-band graphic equalizer • Audio-session integration preview")
                Text(audioStatus, style = MaterialTheme.typography.bodyMedium)
                Text("Suggested preamp: %.1f dB".format(preamp), style = MaterialTheme.typography.titleMedium)
                Text("When a compatible player shares its audio session, slider changes are sent to Android's device EQ. This does not guarantee system-wide processing.")
                frequencies.forEachIndexed { index, label ->
                    Column {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(label)
                            Text("%.1f dB".format(gains[index]))
                        }
                        Slider(
                            value = gains[index],
                            onValueChange = {
                                gains[index] = EqMath.sanitizeBandGain(it)
                                onGainsChanged(gains.toList())
                            },
                            valueRange = -12f..12f,
                            steps = 23
                        )
                    }
                }
                Text("No measured AutoEq profile is claimed for this model.")
            }
        }
    }
}
