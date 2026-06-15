package com.example.focusflowproductivitybycareer.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.focusflowproductivitybycareer.data.model.Career
import com.example.focusflowproductivitybycareer.ui.components.CareerCard
import com.example.focusflowproductivitybycareer.ui.components.FocusFlowTopBar
import com.example.focusflowproductivitybycareer.ui.theme.TextSecondary

@Composable
fun CareerSelectionScreen(
    onCareerSelected: (Career) -> Unit,
    onBack: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        if (onBack != null) {
            FocusFlowTopBar(title = "Change career", onBack = onBack)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .padding(bottom = 24.dp)
        ) {
        Text(
            text = "Choose your career",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "We'll tailor your focus experience",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(Career.entries) { career ->
                CareerCard(
                    career = career,
                    onClick = { onCareerSelected(career) }
                )
            }
        }
        }
    }
}
