package com.example.murdermysterytimerapp.data.repository

import com.example.murdermysterytimerapp.data.local.ScenarioDao
import com.example.murdermysterytimerapp.data.local.toEntity
import com.example.murdermysterytimerapp.data.model.Scenario
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ScenarioRepository(private val dao: ScenarioDao) {

    val allScenarios: Flow<List<Scenario>> = dao.getAllScenarios().map { list ->
        list.map { it.toScenario() }
    }

    suspend fun getScenario(id: String): Scenario? = dao.getScenarioById(id)?.toScenario()

    suspend fun saveScenario(scenario: Scenario) = dao.upsertScenario(scenario.toEntity())

    suspend fun deleteScenario(id: String) = dao.deleteScenario(id)
}
