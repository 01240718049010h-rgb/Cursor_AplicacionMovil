package com.example.focusflowproductivitybycareer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.focusflowproductivitybycareer.data.FocusFlowRepository
import com.example.focusflowproductivitybycareer.data.sample.SampleData
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.util.Calendar

class DashboardViewModel(repository: FocusFlowRepository) : ViewModel() {
    val career = repository.getSelectedCareer()

    val stats: StateFlow<FocusFlowRepository.DashboardStats> = repository.dashboardStats
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = FocusFlowRepository.DashboardStats(0, 0, 0, 0f)
        )

    val greeting: String
        get() {
            val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
            return when {
                hour < 12 -> SampleData.greetings[0]
                hour < 18 -> SampleData.greetings[1]
                hour < 22 -> SampleData.greetings[2]
                else -> SampleData.greetings[3]
            }
        }
}
