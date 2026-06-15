package com.example.murdermysterytimerapp.viewmodel

import android.app.Application
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.core.app.NotificationCompat
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.murdermysterytimerapp.MurderMysteryApp
import com.example.murdermysterytimerapp.data.model.Phase
import com.example.murdermysterytimerapp.data.model.Scenario
import com.example.murdermysterytimerapp.service.TimerService
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TimerUiState(
    val scenario: Scenario? = null,
    val currentPhaseIndex: Int = 0,
    val remainingSeconds: Int = 0,
    val totalPhaseSeconds: Int = 0,
    val isRunning: Boolean = false,
    val isFinished: Boolean = false
) {
    val currentPhase: Phase? get() = scenario?.phases?.getOrNull(currentPhaseIndex)
    val nextPhase: Phase? get() = scenario?.phases?.getOrNull(currentPhaseIndex + 1)
    val totalPhases: Int get() = scenario?.phases?.size ?: 0
    val progressFraction: Float
        get() = if (totalPhaseSeconds > 0)
            (totalPhaseSeconds - remainingSeconds).toFloat() / totalPhaseSeconds
        else 0f
}

class TimerViewModel(application: Application) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(TimerUiState())
    val uiState: StateFlow<TimerUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var bgmPlayer: MediaPlayer? = null

    private val vibrator: Vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        (application.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager).defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        application.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }

    // ── Public API ──────────────────────────────────────────────────────────

    fun loadScenario(scenario: Scenario) {
        cancelTimer()
        releaseBgm()
        val first = scenario.phases.firstOrNull()
        _uiState.value = TimerUiState(
            scenario = scenario,
            currentPhaseIndex = 0,
            remainingSeconds = first?.durationSeconds ?: 0,
            totalPhaseSeconds = first?.durationSeconds ?: 0
        )
    }

    fun togglePlayPause() {
        val state = _uiState.value
        if (state.isFinished || state.scenario == null) return
        if (state.isRunning) pauseTimer() else startTimer()
    }

    fun nextPhase() {
        val state = _uiState.value
        val scenario = state.scenario ?: return
        val nextIndex = state.currentPhaseIndex + 1
        if (nextIndex >= scenario.phases.size) { finishAll(); return }
        jumpToPhase(nextIndex, state.isRunning)
    }

    fun prevPhase() {
        val state = _uiState.value
        if (state.scenario == null) return
        val prevIndex = (state.currentPhaseIndex - 1).coerceAtLeast(0)
        jumpToPhase(prevIndex, state.isRunning)
    }

    // ── Internal ────────────────────────────────────────────────────────────

    private fun startTimer() {
        val state = _uiState.value
        _uiState.value = state.copy(isRunning = true)
        playBgm(state.currentPhase?.audioUri)
        startForegroundService()
        launchCountdown()
    }

    private fun pauseTimer() {
        cancelTimer()
        bgmPlayer?.pause()
        _uiState.value = _uiState.value.copy(isRunning = false)
        stopForegroundService()
    }

    private fun launchCountdown() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1_000)
                val state = _uiState.value
                if (!state.isRunning) break
                if (state.remainingSeconds <= 1) {
                    onPhaseEnd()
                    break
                }
                _uiState.value = state.copy(remainingSeconds = state.remainingSeconds - 1)
            }
        }
    }

    private fun onPhaseEnd() {
        val state = _uiState.value
        val scenario = state.scenario ?: return
        vibrateOnce()
        playNotificationSound()
        val nextIndex = state.currentPhaseIndex + 1
        if (nextIndex >= scenario.phases.size) {
            finishAll()
        } else {
            val next = scenario.phases[nextIndex]
            _uiState.value = state.copy(
                currentPhaseIndex = nextIndex,
                remainingSeconds = next.durationSeconds,
                totalPhaseSeconds = next.durationSeconds
            )
            postPhaseNotification("다음 페이즈: ${next.name}")
            releaseBgm()
            playBgm(next.audioUri)
            launchCountdown()
        }
    }

    private fun jumpToPhase(index: Int, resume: Boolean) {
        cancelTimer()
        releaseBgm()
        val scenario = _uiState.value.scenario ?: return
        val phase = scenario.phases[index]
        _uiState.value = _uiState.value.copy(
            currentPhaseIndex = index,
            remainingSeconds = phase.durationSeconds,
            totalPhaseSeconds = phase.durationSeconds,
            isRunning = resume,
            isFinished = false
        )
        if (resume) {
            playBgm(phase.audioUri)
            launchCountdown()
        }
    }

    private fun finishAll() {
        cancelTimer()
        releaseBgm()
        _uiState.value = _uiState.value.copy(
            remainingSeconds = 0,
            isRunning = false,
            isFinished = true
        )
        stopForegroundService()
        postPhaseNotification("모든 페이즈가 완료되었습니다!")
    }

    private fun cancelTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    // ── Audio ────────────────────────────────────────────────────────────────

    private fun playBgm(audioUri: String?) {
        if (audioUri == null) return
        try {
            val ctx = getApplication<Application>()
            releaseBgm()
            bgmPlayer = MediaPlayer().apply {
                isLooping = true
                setDataSource(ctx, Uri.parse(audioUri))
                prepareAsync()
                setOnPreparedListener { start() }
                setOnErrorListener { _, _, _ -> true }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun releaseBgm() {
        bgmPlayer?.apply { if (isPlaying) stop(); release() }
        bgmPlayer = null
    }

    private fun playNotificationSound() {
        try {
            val ctx = getApplication<Application>()
            val uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
            RingtoneManager.getRingtone(ctx, uri)?.play()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // ── Vibration ────────────────────────────────────────────────────────────

    private fun vibrateOnce() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(600, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(600)
        }
    }

    // ── Notifications ────────────────────────────────────────────────────────

    private fun postPhaseNotification(message: String) {
        val ctx = getApplication<Application>()
        val nm = ctx.getSystemService(NotificationManager::class.java)
        val notification = NotificationCompat.Builder(ctx, MurderMysteryApp.ALERT_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("페이즈 전환")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()
        nm.notify(ALERT_NOTIF_ID, notification)
    }

    // ── Foreground Service ───────────────────────────────────────────────────

    private fun startForegroundService() {
        val ctx = getApplication<Application>()
        val intent = Intent(ctx, TimerService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            ctx.startForegroundService(intent)
        } else {
            ctx.startService(intent)
        }
    }

    private fun stopForegroundService() {
        val ctx = getApplication<Application>()
        ctx.stopService(Intent(ctx, TimerService::class.java))
    }

    // ── Lifecycle ────────────────────────────────────────────────────────────

    override fun onCleared() {
        super.onCleared()
        cancelTimer()
        releaseBgm()
        stopForegroundService()
    }

    companion object {
        private const val ALERT_NOTIF_ID = 2
    }
}
