package com.example.focusflowproductivitybycareer.data.model

import androidx.compose.ui.graphics.Color

enum class TaskPriority(val label: String, val color: Color) {
    LOW("Low", Color(0xFF7EE787)),
    MEDIUM("Medium", Color(0xFFFFA657)),
    HIGH("High", Color(0xFFFF7B72))
}
