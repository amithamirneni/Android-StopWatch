package com.example.stopwatch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StopWatchViewModel : ViewModel() {
    private val _time = MutableStateFlow<Long>(0)
    val time: StateFlow<Long> = _time

    var isRunning = false
    var job: Job? = null

    var reset = false

    fun start() {
        if(isRunning) return
        isRunning = true
        reset=true
        job = viewModelScope.launch {
            while(true){
                delay(10)
                _time.value+=10
            }
        }
    }

    fun pause(){
        isRunning=false
        reset=true
        job?.cancel()
    }

    fun reset(){
        isRunning=false
        reset=false
        job?.cancel()
        _time.value=0
    }
}