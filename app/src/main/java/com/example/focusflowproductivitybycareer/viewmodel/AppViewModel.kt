package com.example.focusflowproductivitybycareer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.focusflowproductivitybycareer.data.FocusFlowRepository
import com.example.focusflowproductivitybycareer.data.model.Career
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AppViewModel(private val repository: FocusFlowRepository) : ViewModel() {
    private val _selectedCareer = MutableStateFlow(repository.getSelectedCareer())
    val selectedCareer: StateFlow<Career?> = _selectedCareer.asStateFlow()

    val isOnboardingComplete: Boolean
        get() = repository.preferences.isOnboardingComplete

    init {
        repository.seedSampleTasksIfEmpty()
    }

    fun refreshCareer() {
        _selectedCareer.value = repository.getSelectedCareer()
    }

    fun selectCareer(career: Career, onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.saveCareer(career)
            _selectedCareer.value = career
            onComplete()
        }
    }
}
