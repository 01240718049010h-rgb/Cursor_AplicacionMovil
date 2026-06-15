package com.example.focusflowproductivitybycareer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.focusflowproductivitybycareer.data.FocusFlowRepository
import com.example.focusflowproductivitybycareer.data.model.Career
import com.example.focusflowproductivitybycareer.data.model.PomodoroMode
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PomodoroUiState(
    val selectedMode: PomodoroMode = PomodoroMode.DEEP_CODING,
    val secondsRemaining: Int = PomodoroMode.DEEP_CODING.workSeconds,
    val totalSeconds: Int = PomodoroMode.DEEP_CODING.workSeconds,
    val isRunning: Boolean = false,
    val isBreak: Boolean = false,
    val progress: Float = 1f
)

class PomodoroViewModel(private val repository: FocusFlowRepository) : ViewModel() {
    private val _state = MutableStateFlow(PomodoroUiState())
    val state: StateFlow<PomodoroUiState> = _state.asStateFlow()

    val career: Career? = repository.getSelectedCareer()
    val motivationalQuote: String = career?.motivationalQuote
        ?: "Stay focused. Great work happens one session at a time."

    private var timerJob: Job? = null
    private var accumulatedWorkSeconds = 0

    fun selectMode(mode: PomodoroMode) {
        if (_state.value.isRunning) return
        pauseTimer()
        _state.value = PomodoroUiState(
            selectedMode = mode,
            secondsRemaining = mode.workSeconds,
            totalSeconds = mode.workSeconds,
            isBreak = false,
            progress = 1f
        )
        accumulatedWorkSeconds = 0
    }

    fun startPause() {
        if (_state.value.isRunning) {
            pauseTimer()
        } else {
            startTimer()
        }
    }

    fun reset() {
        pauseTimer()
        resetTimer(_state.value.selectedMode)
    }

    private fun resetTimer(mode: PomodoroMode) {
        _state.value = PomodoroUiState(
            selectedMode = mode,
            secondsRemaining = mode.workSeconds,
            totalSeconds = mode.workSeconds,
            isRunning = false,
            isBreak = false,
            progress = 1f
        )
        accumulatedWorkSeconds = 0
    }

    private fun startTimer() {
        _state.update { it.copy(isRunning = true) }
        timerJob = viewModelScope.launch {
            while (_state.value.secondsRemaining > 0 && _state.value.isRunning) {
                delay(1000)
                _state.update { current ->
                    val remaining = current.secondsRemaining - 1
                    if (!current.isBreak) {
                        accumulatedWorkSeconds++
                    }
                    current.copy(
                        secondsRemaining = remaining,
                        progress = remaining.toFloat() / current.totalSeconds
                    )
                }
            }
            if (_state.value.secondsRemaining == 0) {
                onSessionComplete()
            }
        }
    }

    private fun pauseTimer() {
        timerJob?.cancel()
        _state.update { it.copy(isRunning = false) }
    }

    private fun onSessionComplete() {
        val current = _state.value
        if (!current.isBreak && accumulatedWorkSeconds > 0) {
            repository.addFocusMinutes(accumulatedWorkSeconds / 60)
        }
        if (current.isBreak) {
            _state.update {
                PomodoroUiState(
                    selectedMode = it.selectedMode,
                    secondsRemaining = it.selectedMode.workSeconds,
                    totalSeconds = it.selectedMode.workSeconds,
                    isBreak = false,
                    progress = 1f
                )
            }
        } else {
            _state.update {
                PomodoroUiState(
                    selectedMode = it.selectedMode,
                    secondsRemaining = it.selectedMode.breakSeconds,
                    totalSeconds = it.selectedMode.breakSeconds,
                    isBreak = true,
                    progress = 1f
                )
            }
        }
        accumulatedWorkSeconds = 0
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
