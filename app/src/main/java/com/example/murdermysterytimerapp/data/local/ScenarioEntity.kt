package com.example.murdermysterytimerapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.murdermysterytimerapp.data.model.Phase
import com.example.murdermysterytimerapp.data.model.Scenario
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

@Entity(tableName = "scenarios")
data class ScenarioEntity(
    @PrimaryKey val id: String,
    val name: String,
    val phasesJson: String
) {
    fun toScenario(): Scenario {
        val type = object : TypeToken<List<Phase>>() {}.type
        val phases: List<Phase> = Gson().fromJson(phasesJson, type) ?: emptyList()
        return Scenario(id = id, name = name, phases = phases)
    }
}

fun Scenario.toEntity(): ScenarioEntity = ScenarioEntity(
    id = id,
    name = name,
    phasesJson = Gson().toJson(phases)
)
