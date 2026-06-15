package com.example.murdermysterytimerapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [ScenarioEntity::class], version = 1, exportSchema = false)
abstract class ScenarioDatabase : RoomDatabase() {
    abstract fun scenarioDao(): ScenarioDao

    companion object {
        @Volatile private var INSTANCE: ScenarioDatabase? = null

        fun getDatabase(context: Context): ScenarioDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(context, ScenarioDatabase::class.java, "scenario_db")
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
