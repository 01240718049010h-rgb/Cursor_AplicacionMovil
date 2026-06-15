package com.example.focusflowproductivitybycareer.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.focusflowproductivitybycareer.ui.screens.CareerSelectionScreen
import com.example.focusflowproductivitybycareer.ui.screens.DashboardScreen
import com.example.focusflowproductivitybycareer.ui.screens.PomodoroScreen
import com.example.focusflowproductivitybycareer.ui.screens.StatisticsScreen
import com.example.focusflowproductivitybycareer.ui.screens.TasksScreen
import com.example.focusflowproductivitybycareer.ui.screens.WelcomeScreen
import com.example.focusflowproductivitybycareer.ui.theme.BackgroundDark
import com.example.focusflowproductivitybycareer.viewmodel.AppViewModel
import com.example.focusflowproductivitybycareer.viewmodel.DashboardViewModel
import com.example.focusflowproductivitybycareer.viewmodel.PomodoroViewModel
import com.example.focusflowproductivitybycareer.viewmodel.StatisticsViewModel
import com.example.focusflowproductivitybycareer.viewmodel.TasksViewModel
import com.example.focusflowproductivitybycareer.viewmodel.ViewModelFactory

@Composable
fun FocusFlowNavGraph(
    navController: NavHostController = rememberNavController(),
    factory: ViewModelFactory,
    startDestination: String
) {
    val appViewModel: AppViewModel = viewModel(factory = factory)
    val career by appViewModel.selectedCareer.collectAsState()

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark),
        enterTransition = {
            fadeIn(tween(300)) + slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Start,
                tween(300)
            )
        },
        exitTransition = {
            fadeOut(tween(300)) + slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Start,
                tween(300)
            )
        },
        popEnterTransition = {
            fadeIn(tween(300)) + slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.End,
                tween(300)
            )
        },
        popExitTransition = {
            fadeOut(tween(300)) + slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.End,
                tween(300)
            )
        }
    ) {
        composable(NavRoutes.WELCOME) {
            WelcomeScreen(
                onGetStarted = {
                    navController.navigate(NavRoutes.CAREER_SELECTION) {
                        popUpTo(NavRoutes.WELCOME) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.CAREER_SELECTION) {
            val canGoBack = navController.previousBackStackEntry != null
            CareerSelectionScreen(
                onCareerSelected = { selected ->
                    appViewModel.selectCareer(selected) {
                        navController.navigate(NavRoutes.DASHBOARD) {
                            popUpTo(NavRoutes.CAREER_SELECTION) { inclusive = true }
                        }
                    }
                },
                onBack = if (canGoBack) {
                    { navController.popBackStack() }
                } else {
                    null
                }
            )
        }

        composable(NavRoutes.DASHBOARD) {
            val dashboardViewModel: DashboardViewModel = viewModel(factory = factory)
            DashboardScreen(
                viewModel = dashboardViewModel,
                career = career,
                onBack = { navController.navigate(NavRoutes.CAREER_SELECTION) },
                onNavigateToTasks = { navController.navigate(NavRoutes.TASKS) },
                onNavigateToPomodoro = { navController.navigate(NavRoutes.POMODORO) },
                onNavigateToStatistics = { navController.navigate(NavRoutes.STATISTICS) }
            )
        }

        composable(NavRoutes.TASKS) {
            val tasksViewModel: TasksViewModel = viewModel(factory = factory)
            TasksScreen(
                viewModel = tasksViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(NavRoutes.POMODORO) {
            val pomodoroViewModel: PomodoroViewModel = viewModel(factory = factory)
            PomodoroScreen(
                viewModel = pomodoroViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(NavRoutes.STATISTICS) {
            val statisticsViewModel: StatisticsViewModel = viewModel(factory = factory)
            StatisticsScreen(
                viewModel = statisticsViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
