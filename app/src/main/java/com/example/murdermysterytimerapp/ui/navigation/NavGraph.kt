package com.example.murdermysterytimerapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.murdermysterytimerapp.data.repository.ScenarioRepository
import com.example.murdermysterytimerapp.ui.screen.ScenarioEditScreen
import com.example.murdermysterytimerapp.ui.screen.ScenarioListScreen
import com.example.murdermysterytimerapp.ui.screen.TimerScreen
import com.example.murdermysterytimerapp.viewmodel.ScenarioViewModel
import com.example.murdermysterytimerapp.viewmodel.TimerViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    repository: ScenarioRepository
) {
    val scenarioVm: ScenarioViewModel = viewModel(factory = ScenarioViewModel.Factory(repository))
    val timerVm: TimerViewModel = viewModel()

    NavHost(navController = navController, startDestination = Screen.ScenarioList.route) {
        composable(Screen.ScenarioList.route) {
            ScenarioListScreen(
                viewModel = scenarioVm,
                onNavigateToEdit = { id -> navController.navigate(Screen.ScenarioEdit.createRoute(id)) },
                onNavigateToTimer = { id -> navController.navigate(Screen.Timer.createRoute(id)) }
            )
        }
        composable(Screen.ScenarioEdit.route) { backStack ->
            val scenarioId = backStack.arguments?.getString("scenarioId")
                ?.takeIf { it != "new" }
            ScenarioEditScreen(
                scenarioId = scenarioId,
                viewModel = scenarioVm,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Timer.route) { backStack ->
            val scenarioId = backStack.arguments?.getString("scenarioId") ?: return@composable
            TimerScreen(
                scenarioId = scenarioId,
                scenarioViewModel = scenarioVm,
                timerViewModel = timerVm,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
