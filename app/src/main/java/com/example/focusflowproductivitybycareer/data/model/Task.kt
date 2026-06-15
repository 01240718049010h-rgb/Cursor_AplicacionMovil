package com.example.focusflowproductivitybycareer.data.model

data class Task(
    val id: Long,
    val title: String,
    val priority: TaskPriority,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
