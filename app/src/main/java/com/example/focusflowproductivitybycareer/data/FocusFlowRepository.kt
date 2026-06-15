package com.example.focusflowproductivitybycareer.data

import android.content.Context
import com.example.focusflowproductivitybycareer.data.local.FocusFlowPreferences
import com.example.focusflowproductivitybycareer.data.local.TaskStorage
import com.example.focusflowproductivitybycareer.data.model.Career
import com.example.focusflowproductivitybycareer.data.model.Task
import com.example.focusflowproductivitybycareer.data.model.TaskPriority
import com.example.focusflowproductivitybycareer.data.sample.SampleData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FocusFlowRepository(context: Context) {
    private val taskStorage = TaskStorage(context)
    val preferences = FocusFlowPreferences(context)

    val tasks: Flow<List<Task>> = taskStorage.tasks

    fun getSelectedCareer(): Career? = Career.fromId(preferences.selectedCareerId)

    fun seedSampleTasksIfEmpty() {
        if (taskStorage.getTasks().isEmpty()) {
            taskStorage.saveTasks(SampleData.defaultTasks)
        }
    }

    fun saveCareer(career: Career) {
        preferences.selectedCareerId = career.name
        preferences.isOnboardingComplete = true
    }

    fun addTask(title: String, priority: TaskPriority) {
        taskStorage.addTask(title.trim(), priority)
    }

    fun toggleTask(task: Task) {
        val willBeCompleted = !task.isCompleted
        taskStorage.updateTask(task.copy(isCompleted = willBeCompleted))
        if (willBeCompleted) {
            preferences.incrementTasksCompletedToday()
        }
    }

    fun deleteTask(task: Task) {
        taskStorage.deleteTask(task)
    }

    fun addFocusMinutes(minutes: Int) {
        preferences.addFocusMinutes(minutes)
    }

    val dashboardStats: Flow<DashboardStats> = tasks.map { taskList ->
        val completed = taskList.count { it.isCompleted }
        val total = taskList.size
        DashboardStats(
            tasksCompleted = completed,
            totalTasks = total,
            focusMinutesToday = preferences.focusMinutesToday,
            dailyProgress = if (total == 0) 0f else completed.toFloat() / total
        )
    }

    data class DashboardStats(
        val tasksCompleted: Int,
        val totalTasks: Int,
        val focusMinutesToday: Int,
        val dailyProgress: Float
    )
}
