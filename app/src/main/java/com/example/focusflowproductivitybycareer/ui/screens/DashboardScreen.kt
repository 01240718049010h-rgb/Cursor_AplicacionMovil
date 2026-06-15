package com.example.focusflowproductivitybycareer.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.focusflowproductivitybycareer.data.model.Career
import com.example.focusflowproductivitybycareer.ui.components.AnimatedProgressBar
import com.example.focusflowproductivitybycareer.ui.components.GradientCard
import com.example.focusflowproductivitybycareer.ui.components.QuickAccessCard
import com.example.focusflowproductivitybycareer.ui.theme.BackgroundDark
import com.example.focusflowproductivitybycareer.ui.theme.PrimaryBlue
import com.example.focusflowproductivitybycareer.ui.theme.SecondaryGreen
import com.example.focusflowproductivitybycareer.ui.theme.TertiaryPurple
import com.example.focusflowproductivitybycareer.ui.theme.TextSecondary
import com.example.focusflowproductivitybycareer.viewmodel.DashboardViewModel

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    career: Career?,
    onBack: () -> Unit,
    onNavigateToTasks: () -> Unit,
    onNavigateToPomodoro: () -> Unit,
    onNavigateToStatistics: () -> Unit
) {
    val stats by viewModel.stats.collectAsState()
    val accent = career?.accentColor ?: PrimaryBlue

    Scaffold(
        containerColor = BackgroundDark
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${viewModel.greeting} 👋",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = career?.displayName ?: "Your career",
                        style = MaterialTheme.typography.bodyLarge,
                        color = accent
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            GradientCard(
                modifier = Modifier.fillMaxWidth(),
                gradientStart = accent.copy(alpha = 0.3f),
                gradientEnd = androidx.compose.ui.graphics.Color(0xFF161B22),
                borderColor = accent.copy(alpha = 0.5f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Daily progress",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${stats.tasksCompleted}/${stats.totalTasks}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = accent
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                AnimatedProgressBar(
                    progress = stats.dailyProgress,
                    modifier = Modifier.fillMaxWidth(),
                    height = 10.dp,
                    progressColors = listOf(accent, PrimaryBlue)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "${(stats.dailyProgress * 100).toInt()}% of tasks done",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatMiniCard(
                    label = "Tasks done",
                    value = "${stats.tasksCompleted}/${stats.totalTasks}",
                    modifier = Modifier.weight(1f)
                )
                StatMiniCard(
                    label = "Focus today",
                    value = "${stats.focusMinutesToday} min",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Quick access",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickAccessCard(
                    title = "Tasks",
                    icon = Icons.Filled.CheckCircle,
                    accentColor = SecondaryGreen,
                    onClick = onNavigateToTasks,
                    modifier = Modifier
                        .weight(1f)
                        .height(120.dp)
                )
                QuickAccessCard(
                    title = "Pomodoro",
                    icon = Icons.Filled.Timer,
                    accentColor = accent,
                    onClick = onNavigateToPomodoro,
                    modifier = Modifier
                        .weight(1f)
                        .height(120.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            QuickAccessCard(
                title = "Statistics",
                icon = Icons.Filled.BarChart,
                accentColor = TertiaryPurple,
                onClick = onNavigateToStatistics,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            )
        }
    }
}

@Composable
private fun StatMiniCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    GradientCard(
        modifier = modifier.height(108.dp),
        cornerRadius = 14.dp
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
