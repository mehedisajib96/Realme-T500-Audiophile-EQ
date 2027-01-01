package com.mehedisajib.t500eq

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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EqScreen() }
    }
}

@Composable
private fun EqScreen() {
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
                Text("10-band graphic equalizer • Prototype")
                Text("Suggested preamp: %.1f dB".format(preamp), style = MaterialTheme.typography.titleMedium)
                Text("Audio processing is not connected yet. Changes currently update the interface only.")
                frequencies.forEachIndexed { index, label ->
                    Column {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(label)
                            Text("%.1f dB".format(gains[index]))
                        }
                        Slider(
                            value = gains[index],
                            onValueChange = { gains[index] = EqMath.sanitizeBandGain(it) },
                            valueRange = -12f..12f,
                            steps = 23
                        )
                    }
                }
                Text("No AutoEq measurement is claimed for this model.")
            }
        }
    }
}
