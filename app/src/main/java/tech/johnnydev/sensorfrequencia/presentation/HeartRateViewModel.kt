package tech.johnnydev.sensorfrequencia.presentation

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel

class HeartRateViewModel : ViewModel() {

    private val hearRateViewModel = mutableIntStateOf(0)

    val heartRate: State<Int> get() = hearRateViewModel

    fun updateHeartRate(newValueHearRate: Int) {
        hearRateViewModel.intValue = newValueHearRate
    }

}