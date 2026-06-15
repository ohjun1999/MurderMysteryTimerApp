package com.example.murdermysterytimerapp

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import com.example.murdermysterytimerapp.data.local.ScenarioDatabase
import com.example.murdermysterytimerapp.data.repository.ScenarioRepository

class MurderMysteryApp : Application() {

    val database by lazy { ScenarioDatabase.getDatabase(this) }
    val repository by lazy { ScenarioRepository(database.scenarioDao()) }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val timerChannel = NotificationChannel(
                TIMER_CHANNEL_ID,
                "타이머 진행",
                NotificationManager.IMPORTANCE_LOW
            ).apply { description = "타이머 실행 중 상태바 알림" }

            val alertChannel = NotificationChannel(
                ALERT_CHANNEL_ID,
                "페이즈 알림",
                NotificationManager.IMPORTANCE_HIGH
            ).apply { description = "페이즈 전환 알림" }

            getSystemService(NotificationManager::class.java).apply {
                createNotificationChannel(timerChannel)
                createNotificationChannel(alertChannel)
            }
        }
    }

    companion object {
        const val TIMER_CHANNEL_ID = "timer_channel"
        const val ALERT_CHANNEL_ID = "alert_channel"
    }
}
