package com.example.focusflowproductivitybycareer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.focusflowproductivitybycareer.data.FocusFlowRepository
import com.example.focusflowproductivitybycareer.data.model.Task
import com.example.focusflowproductivitybycareer.data.model.TaskPriority
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TasksViewModel(private val repository: FocusFlowRepository) : ViewModel() {
    val tasks: StateFlow<List<Task>> = repository.tasks
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun addTask(title: String, priority: TaskPriority) {
        if (title.isBlank()) return
        viewModelScope.launch {
            repository.addTask(title, priority)
        }
    }

    fun toggleTask(task: Task) {
        viewModelScope.launch {
            repository.toggleTask(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }
}
