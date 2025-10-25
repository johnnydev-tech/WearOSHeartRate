package tech.johnnydev.sensorfrequencia.presentation

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel

class HeartRateViewModel : ViewModel() {
    private val heartRateViewModel = mutableIntStateOf(0)
    val heartRate: State<Int> get() = heartRateViewModel

    private var lastUpdateHeartRate = 0L


    fun updateHeartRate(newRate: Int) {
        val now = System.currentTimeMillis()

        if (now - lastUpdateHeartRate > 5000) {
            heartRateViewModel.intValue = newRate
            lastUpdateHeartRate = now
        }
    }
}