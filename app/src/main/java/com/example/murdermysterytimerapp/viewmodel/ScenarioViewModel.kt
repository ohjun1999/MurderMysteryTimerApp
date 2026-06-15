package com.example.murdermysterytimerapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.murdermysterytimerapp.data.model.Scenario
import com.example.murdermysterytimerapp.data.repository.ScenarioRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ScenarioViewModel(private val repository: ScenarioRepository) : ViewModel() {

    val scenarios: StateFlow<List<Scenario>> = repository.allScenarios
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun saveScenario(scenario: Scenario) = viewModelScope.launch {
        repository.saveScenario(scenario)
    }

    fun deleteScenario(id: String) = viewModelScope.launch {
        repository.deleteScenario(id)
    }

    suspend fun getScenario(id: String): Scenario? = repository.getScenario(id)

    class Factory(private val repository: ScenarioRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            ScenarioViewModel(repository) as T
    }
}
