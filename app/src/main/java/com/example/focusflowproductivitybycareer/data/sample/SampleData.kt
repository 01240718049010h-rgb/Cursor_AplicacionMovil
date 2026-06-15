package com.example.focusflowproductivitybycareer.data.sample

import com.example.focusflowproductivitybycareer.data.model.Task
import com.example.focusflowproductivitybycareer.data.model.TaskPriority

object SampleData {
    val defaultTasks = listOf(
        Task(
            id = 1,
            title = "Review lecture notes",
            priority = TaskPriority.MEDIUM,
            isCompleted = false
        ),
        Task(
            id = 2,
            title = "Complete assignment draft",
            priority = TaskPriority.HIGH,
            isCompleted = true
        ),
        Task(
            id = 3,
            title = "Organize study materials",
            priority = TaskPriority.LOW,
            isCompleted = false
        )
    )

    val greetings = listOf(
        "Good morning",
        "Good afternoon",
        "Good evening",
        "Ready to focus"
    )
}
