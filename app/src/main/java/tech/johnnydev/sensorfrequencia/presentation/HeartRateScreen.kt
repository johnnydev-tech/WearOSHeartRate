package tech.johnnydev.sensorfrequencia.presentation

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.wear.tooling.preview.devices.WearDevices

@Composable
fun HeartRateScreen(heartRate: Int) {
    val (backgroundColor, statusText) = when (heartRate) {
        0 -> Pair(Color.Gray, "Morreu?")
        in 1..50 -> Pair(Color(0xFFFFA000), "Baixa")
        in 51..100 -> Pair(Color(0xFF1B5E20), "Normal")
        in 101..120 -> Pair(Color(0xFFFFA000), "Alterada")
        else -> Pair(Color.Red, "Alta")
    }

    val animateColor by animateColorAsState(targetValue = backgroundColor, label = "bgColor")

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(animateColor),
        color = animateColor
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {

            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                Text(
                    text = "Frequencia Cardiaca",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "$heartRate bpm",
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White
                )

                Text(
                    text = statusText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White
                )

            }

        }
    }
}

@Preview(device = WearDevices.LARGE_ROUND, showSystemUi = true)
@Composable
fun DefaultPreview() {
    HeartRateScreen(heartRate = 85)
}