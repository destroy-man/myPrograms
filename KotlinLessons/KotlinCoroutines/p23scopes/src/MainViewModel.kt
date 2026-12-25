package ru.korobeynikov.p23scopes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class MainViewModel : ViewModel() {
    init {
        Utils.log("launch")
        viewModelScope.launch {
            while (true) {
                delay(1.seconds)
                Utils.log("work")
            }
        }
    }
}