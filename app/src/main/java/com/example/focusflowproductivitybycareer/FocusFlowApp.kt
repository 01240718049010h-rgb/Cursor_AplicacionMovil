package com.example.focusflowproductivitybycareer

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.focusflowproductivitybycareer.data.FocusFlowRepository
import com.example.focusflowproductivitybycareer.navigation.FocusFlowNavGraph
import com.example.focusflowproductivitybycareer.navigation.NavRoutes
import com.example.focusflowproductivitybycareer.ui.theme.BackgroundDark
import com.example.focusflowproductivitybycareer.ui.theme.FocusFlowTheme
import com.example.focusflowproductivitybycareer.viewmodel.ViewModelFactory

@Composable
fun FocusFlowApp() {
    val context = LocalContext.current
    val repository = remember { FocusFlowRepository(context.applicationContext) }
    val factory = remember { ViewModelFactory(repository) }

    val startDestination = if (repository.preferences.isOnboardingComplete) {
        NavRoutes.DASHBOARD
    } else {
        NavRoutes.WELCOME
    }

    FocusFlowTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = BackgroundDark
        ) {
            FocusFlowNavGraph(
                factory = factory,
                startDestination = startDestination
            )
        }
    }
}
