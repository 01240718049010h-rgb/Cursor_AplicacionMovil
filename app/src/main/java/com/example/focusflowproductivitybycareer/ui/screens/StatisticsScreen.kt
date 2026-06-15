package com.example.focusflowproductivitybycareer.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.example.focusflowproductivitybycareer.ui.components.FocusFlowTopBar
import com.example.focusflowproductivitybycareer.ui.components.GradientCard
import com.example.focusflowproductivitybycareer.ui.theme.GradientEnd
import com.example.focusflowproductivitybycareer.ui.theme.GradientStart
import com.example.focusflowproductivitybycareer.ui.theme.PrimaryBlue
import com.example.focusflowproductivitybycareer.ui.theme.SecondaryGreen
import com.example.focusflowproductivitybycareer.ui.theme.SurfaceVariantDark
import com.example.focusflowproductivitybycareer.ui.theme.TertiaryPurple
import com.example.focusflowproductivitybycareer.ui.theme.TextSecondary
import com.example.focusflowproductivitybycareer.viewmodel.StatisticsViewModel

@Composable
fun StatisticsScreen(
    viewModel: StatisticsViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val dayLabels = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        FocusFlowTopBar(title = "Statistics", onBack = onBack)

        Column(modifier = Modifier.padding(horizontal = 24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    label = "Tasks today",
                    value = state.tasksCompletedToday.toString(),
                    modifier = Modifier.weight(1f),
                    accent = SecondaryGreen
                )
                StatCard(
                    label = "Focus min",
                    value = state.focusMinutesToday.toString(),
                    modifier = Modifier.weight(1f),
                    accent = PrimaryBlue
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            GradientCard(
                modifier = Modifier.fillMaxWidth(),
                gradientStart = TertiaryPurple.copy(alpha = 0.25f),
                borderColor = TertiaryPurple.copy(alpha = 0.4f)
            ) {
                Text(
                    text = "Productivity score",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${state.productivityScore}%",
                    style = MaterialTheme.typography.displayLarge,
                    color = TertiaryPurple
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Weekly focus (minutes)",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(16.dp))

            WeeklyChart(
                data = state.weeklyFocusMinutes,
                labels = dayLabels,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    accent: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    GradientCard(
        modifier = modifier.height(100.dp),
        gradientStart = accent.copy(alpha = 0.2f),
        borderColor = accent.copy(alpha = 0.35f),
        cornerRadius = 14.dp
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = value, style = MaterialTheme.typography.headlineSmall, color = accent)
    }
}

@Composable
private fun WeeklyChart(
    data: List<Int>,
    labels: List<String>,
    modifier: Modifier = Modifier
) {
    val maxValue = (data.maxOrNull() ?: 1).coerceAtLeast(1).toFloat()

    GradientCard(modifier = modifier) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            ) {
                val barCount = data.size.coerceAtMost(labels.size)
                val barWidth = size.width / (barCount * 2f)
                val chartHeight = size.height

                data.take(barCount).forEachIndexed { index, value ->
                    val barHeight = (value / maxValue) * chartHeight
                    val left = barWidth + index * barWidth * 2f
                    val top = size.height - barHeight

                    drawRoundRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(GradientStart, GradientEnd)
                        ),
                        topLeft = Offset(left, top),
                        size = Size(barWidth, barHeight),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                labels.forEach { label ->
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}
