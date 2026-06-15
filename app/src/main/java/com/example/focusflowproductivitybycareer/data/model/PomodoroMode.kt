package com.example.focusflowproductivitybycareer.data.model

enum class PomodoroMode(
    val label: String,
    val workMinutes: Int,
    val breakMinutes: Int
) {
    DEEP_CODING("Deep Coding", 25, 5),
    DEBUG_SESSION("Debug Session", 45, 10),
    SPRINT_MODE("Sprint Mode", 60, 15);

    val workSeconds: Int get() = workMinutes * 60
    val breakSeconds: Int get() = breakMinutes * 60
}
