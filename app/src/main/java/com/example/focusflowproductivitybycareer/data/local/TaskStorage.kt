package com.example.focusflowproductivitybycareer.data.local

import android.content.Context
import com.example.focusflowproductivitybycareer.data.model.Task
import com.example.focusflowproductivitybycareer.data.model.TaskPriority
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskStorage(context: Context) {
    private val prefs = context.getSharedPreferences(TASKS_PREFS, Context.MODE_PRIVATE)
    private val _tasks = MutableStateFlow(loadTasks())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    fun getTasks(): List<Task> = _tasks.value

    fun saveTasks(tasks: List<Task>) {
        val encoded = tasks.joinToString(SEPARATOR_RECORD) { task ->
            listOf(
                task.id.toString(),
                task.title.replace(SEPARATOR_FIELD, " "),
                task.priority.name,
                task.isCompleted.toString(),
                task.createdAt.toString()
            ).joinToString(SEPARATOR_FIELD)
        }
        prefs.edit().putString(KEY_TASKS, encoded).apply()
        _tasks.value = tasks
    }

    fun addTask(title: String, priority: TaskPriority): Task {
        val current = getTasks()
        val newId = (current.maxOfOrNull { it.id } ?: 0L) + 1L
        val task = Task(id = newId, title = title, priority = priority)
        saveTasks(current + task)
        return task
    }

    fun updateTask(task: Task) {
        saveTasks(getTasks().map { if (it.id == task.id) task else it })
    }

    fun deleteTask(task: Task) {
        saveTasks(getTasks().filter { it.id != task.id })
    }

    private fun loadTasks(): List<Task> {
        val raw = prefs.getString(KEY_TASKS, null) ?: return emptyList()
        if (raw.isBlank()) return emptyList()
        return raw.split(SEPARATOR_RECORD).mapNotNull { record ->
            val parts = record.split(SEPARATOR_FIELD)
            if (parts.size < 5) return@mapNotNull null
            try {
                Task(
                    id = parts[0].toLong(),
                    title = parts[1],
                    priority = TaskPriority.valueOf(parts[2]),
                    isCompleted = parts[3].toBoolean(),
                    createdAt = parts[4].toLong()
                )
            } catch (_: Exception) {
                null
            }
        }
    }

    companion object {
        private const val TASKS_PREFS = "focusflow_tasks"
        private const val KEY_TASKS = "tasks_data"
        private const val SEPARATOR_RECORD = ";;"
        private const val SEPARATOR_FIELD = "::"
    }
}
