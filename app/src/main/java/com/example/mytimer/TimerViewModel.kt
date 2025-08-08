package com.example.mytimer

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.Job
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class TimerViewModel: ViewModel() {

    private var _seconds = MutableLiveData(0)
    private var _minutes = MutableLiveData(0)
    private var _hour = MutableLiveData(0)

    val seconds: LiveData<Int> get() = _seconds
    val minutes: LiveData<Int> get() = _minutes
    val hour: LiveData<Int> get() = _hour

    private var timerJob: Job? = null
    private var flag = false

    fun timerStart() {
        if (flag) return
        flag = true
        timerJob = viewModelScope.launch {
            while (flag) {
                delay(1000)
                _seconds.value = (_seconds.value ?: 0) + 1

                if (_seconds.value == 60) {
                    _seconds.value = 0
                    _minutes.value = (_minutes.value ?: 0) + 1
                }
                if (_minutes.value == 60) {
                    _minutes.value = 0
                    _hour.value = (_hour.value ?: 0) + 1
                }
                if (_hour.value == 24) _hour.value = 0
            }
        }
    }
    fun timerStop() {
        flag = false
        timerJob?.cancel()
    }
}