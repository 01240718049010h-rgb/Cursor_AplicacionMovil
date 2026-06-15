package com.example.focusflowproductivitybycareer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.focusflowproductivitybycareer.data.FocusFlowRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class StatisticsUiState(
    val tasksCompletedToday: Int = 0,
    val totalTasks: Int = 0,
    val focusMinutesToday: Int = 0,
    val productivityScore: Int = 0,
    val weeklyFocusMinutes: List<Int> = List(7) { 0 }
)

class StatisticsViewModel(private val repository: FocusFlowRepository) : ViewModel() {
    val uiState: StateFlow<StatisticsUiState> = repository.tasks.map { tasks ->
        val completed = tasks.count { it.isCompleted }
        val total = tasks.size
        val prefs = repository.preferences
        StatisticsUiState(
            tasksCompletedToday = prefs.tasksCompletedToday,
            totalTasks = total,
            focusMinutesToday = prefs.focusMinutesToday,
            productivityScore = prefs.getProductivityScore(completed, total),
            weeklyFocusMinutes = prefs.getWeeklyFocusMinutes()
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = StatisticsUiState()
    )
}
