package com.example.focusflowproductivitybycareer.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.focusflowproductivitybycareer.data.model.PomodoroMode
import com.example.focusflowproductivitybycareer.ui.components.FocusFlowTopBar
import com.example.focusflowproductivitybycareer.ui.components.GradientCard
import com.example.focusflowproductivitybycareer.ui.theme.PrimaryBlue
import com.example.focusflowproductivitybycareer.ui.theme.TextSecondary
import com.example.focusflowproductivitybycareer.viewmodel.PomodoroViewModel

@Composable
fun PomodoroScreen(
    viewModel: PomodoroViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val accent = viewModel.career?.accentColor ?: PrimaryBlue

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 24.dp)
    ) {
        FocusFlowTopBar(title = "Pomodoro", onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PomodoroMode.entries.forEach { mode ->
                    FilterChip(
                        selected = state.selectedMode == mode,
                        onClick = { viewModel.selectMode(mode) },
                        label = { Text(mode.label, style = MaterialTheme.typography.labelMedium) },
                        modifier = Modifier.weight(1f),
                        enabled = !state.isRunning,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = accent.copy(alpha = 0.25f),
                            selectedLabelColor = accent
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            CircularTimerProgress(
                progress = state.progress,
                secondsRemaining = state.secondsRemaining,
                accentColor = accent,
                isBreak = state.isBreak
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = if (state.isBreak) "Break time" else "Focus session",
                style = MaterialTheme.typography.titleMedium,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { viewModel.startPause() },
                    colors = ButtonDefaults.buttonColors(containerColor = accent)
                ) {
                    Icon(
                        imageVector = if (state.isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = null
                    )
                    Text(
                        text = if (state.isRunning) "Pause" else "Start",
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
                OutlinedButton(onClick = { viewModel.reset() }) {
                    Icon(Icons.Filled.Refresh, contentDescription = "Reset")
                    Text("Reset", modifier = Modifier.padding(start = 8.dp))
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            GradientCard(
                modifier = Modifier.fillMaxWidth(),
                gradientStart = accent.copy(alpha = 0.2f),
                borderColor = accent.copy(alpha = 0.4f)
            ) {
                Text(
                    text = "\"${viewModel.motivationalQuote}\"",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun CircularTimerProgress(
    progress: Float,
    secondsRemaining: Int,
    accentColor: androidx.compose.ui.graphics.Color,
    isBreak: Boolean
) {
    val minutes = secondsRemaining / 60
    val seconds = secondsRemaining % 60
    val timeText = "%02d:%02d".format(minutes, seconds)

    androidx.compose.foundation.layout.Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(220.dp)
    ) {
        androidx.compose.material3.CircularProgressIndicator(
            progress = { progress },
            modifier = Modifier.size(220.dp),
            strokeWidth = 10.dp,
            color = accentColor,
            trackColor = androidx.compose.ui.graphics.Color(0xFF21262D)
        )
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = timeText,
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = if (isBreak) "Break" else "Work",
                style = MaterialTheme.typography.labelLarge,
                color = TextSecondary
            )
        }
    }
}
