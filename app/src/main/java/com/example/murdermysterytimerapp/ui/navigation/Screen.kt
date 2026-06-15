package com.example.murdermysterytimerapp.ui.navigation

sealed class Screen(val route: String) {
    object ScenarioList : Screen("scenario_list")
    object ScenarioEdit : Screen("scenario_edit/{scenarioId}") {
        fun createRoute(scenarioId: String?) = "scenario_edit/${scenarioId ?: "new"}"
    }
    object Timer : Screen("timer/{scenarioId}") {
        fun createRoute(scenarioId: String) = "timer/$scenarioId"
    }
}
