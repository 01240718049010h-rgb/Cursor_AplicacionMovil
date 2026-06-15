package com.example.focusflowproductivitybycareer.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Architecture
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class Career(
    val displayName: String,
    val accentColor: Color,
    val icon: ImageVector,
    val motivationalQuote: String
) {
    SOFTWARE_ENGINEERING(
        displayName = "Software Engineering",
        accentColor = Color(0xFF58A6FF),
        icon = Icons.Filled.Code,
        motivationalQuote = "Great software is built one focused session at a time."
    ),
    MEDICINE(
        displayName = "Medicine",
        accentColor = Color(0xFFFF7B72),
        icon = Icons.Filled.LocalHospital,
        motivationalQuote = "Every hour of study brings you closer to saving lives."
    ),
    LAW(
        displayName = "Law",
        accentColor = Color(0xFFD2A8FF),
        icon = Icons.Filled.Balance,
        motivationalQuote = "Precision in study builds precision in argument."
    ),
    ARCHITECTURE(
        displayName = "Architecture",
        accentColor = Color(0xFFFFA657),
        icon = Icons.Filled.Architecture,
        motivationalQuote = "Great structures begin with focused design sessions."
    ),
    DESIGN(
        displayName = "Design",
        accentColor = Color(0xFFFF79C6),
        icon = Icons.Filled.Brush,
        motivationalQuote = "Creativity flows when distractions fade away."
    );

    companion object {
        fun fromId(id: String?): Career? =
            entries.find { it.name == id }
    }
}
