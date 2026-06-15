package com.example.murdermysterytimerapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.murdermysterytimerapp.ui.theme.BgGray
import com.example.murdermysterytimerapp.ui.theme.ButtonDisabledBg
import com.example.murdermysterytimerapp.ui.theme.ButtonDisabledText
import com.example.murdermysterytimerapp.ui.theme.ColorBorder
import com.example.murdermysterytimerapp.ui.theme.ColorEndOp
import com.example.murdermysterytimerapp.ui.theme.ColorSurface
import com.example.murdermysterytimerapp.ui.theme.ColorTextPrimary
import com.example.murdermysterytimerapp.ui.theme.ColorTextSecondary
import com.example.murdermysterytimerapp.ui.theme.Primary
import com.example.murdermysterytimerapp.ui.theme.SpoqaHanSansNeo
import com.example.murdermysterytimerapp.ui.theme.TRPTypography
import com.example.murdermysterytimerapp.viewmodel.ScenarioViewModel
import com.example.murdermysterytimerapp.viewmodel.TimerUiState
import com.example.murdermysterytimerapp.viewmodel.TimerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimerScreen(
    scenarioId: String,
    scenarioViewModel: ScenarioViewModel,
    timerViewModel: TimerViewModel,
    onNavigateBack: () -> Unit
) {
    val state by timerViewModel.uiState.collectAsState()

    // Keep screen on while this screen is visible
    val view = LocalView.current
    DisposableEffect(Unit) {
        view.keepScreenOn = true
        onDispose { view.keepScreenOn = false }
    }

    // Load scenario once
    LaunchedEffect(scenarioId) {
        val scenario = scenarioViewModel.getScenario(scenarioId)
        if (scenario != null && state.scenario?.id != scenarioId) {
            timerViewModel.loadScenario(scenario)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        state.scenario?.name ?: "타이머",
                        style = TRPTypography.Title1Bold,
                        color = ColorTextPrimary,
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "뒤로")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = BgGray
    ) { padding ->
        if (state.scenario == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Primary)
            }
        } else {
            TimerContent(
                state = state,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                onToggle = { timerViewModel.togglePlayPause() },
                onPrev = { timerViewModel.prevPhase() },
                onNext = { timerViewModel.nextPhase() }
            )
        }
    }
}

@Composable
private fun TimerContent(
    state: TimerUiState,
    modifier: Modifier = Modifier,
    onToggle: () -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit
) {
    Column(
        modifier = modifier.padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ── Phase counter ─────────────────────────────────────────────────
        Text(
            text = "페이즈 ${state.currentPhaseIndex + 1} / ${state.totalPhases}",
            style = TRPTypography.Label1NormalMedium,
            color = ColorTextSecondary
        )

        Spacer(Modifier.height(16.dp))

        // ── Current phase name ────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(12.dp))
                .padding(horizontal = 20.dp, vertical = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = state.currentPhase?.name?.ifBlank { "페이즈 ${state.currentPhaseIndex + 1}" }
                    ?: "-",
                style = TRPTypography.Headline2Bold,
                color = ColorTextPrimary,
                textAlign = TextAlign.Center
            )
        }

        Spacer(Modifier.height(32.dp))

        // ── Countdown ─────────────────────────────────────────────────────
        val timeColor = when {
            state.isFinished -> ColorEndOp
            state.remainingSeconds <= 30 && state.remainingSeconds > 0 -> ColorEndOp
            else -> Primary
        }
        Text(
            text = if (state.isFinished) "완료!" else formatTime(state.remainingSeconds),
            style = androidx.compose.ui.text.TextStyle(
                fontFamily = SpoqaHanSansNeo,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                fontSize = 80.sp,
                letterSpacing = (-0.02).em
            ),
            color = timeColor,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(16.dp))

        // ── Progress bar ──────────────────────────────────────────────────
        LinearProgressIndicator(
            progress = { state.progressFraction },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = timeColor,
            trackColor = ColorBorder,
            strokeCap = StrokeCap.Round
        )

        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                formatTime(state.totalPhaseSeconds - state.remainingSeconds) + " 경과",
                style = TRPTypography.Caption1Regular,
                color = ColorTextSecondary
            )
            Text(
                formatTime(state.remainingSeconds) + " 남음",
                style = TRPTypography.Caption1Regular,
                color = ColorTextSecondary
            )
        }

        Spacer(Modifier.height(32.dp))

        // ── Next phase preview ────────────────────────────────────────────
        if (state.nextPhase != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ColorSurface, RoundedCornerShape(8.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "다음",
                        style = TRPTypography.Caption1Regular,
                        color = ColorTextSecondary,
                        modifier = Modifier.width(36.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        state.nextPhase!!.name.ifBlank { "페이즈 ${state.currentPhaseIndex + 2}" },
                        style = TRPTypography.Body2NormalMedium,
                        color = ColorTextPrimary
                    )
                    Spacer(Modifier.weight(1f))
                    Text(
                        formatTime(state.nextPhase!!.durationSeconds),
                        style = TRPTypography.Body2NormalRegular,
                        color = ColorTextSecondary
                    )
                }
            }
        } else if (!state.isFinished) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ColorSurface, RoundedCornerShape(8.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("마지막 페이즈", style = TRPTypography.Body2NormalRegular, color = ColorTextSecondary)
            }
        }

        Spacer(Modifier.weight(1f))

        // ── Controls ──────────────────────────────────────────────────────
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Prev
            FilledIconButton(
                onClick = onPrev,
                modifier = Modifier.size(56.dp),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = ColorSurface,
                    contentColor = ColorTextPrimary
                )
            ) {
                Icon(
                    painter = painterResource(android.R.drawable.ic_media_previous),
                    contentDescription = "이전 페이즈",
                    modifier = Modifier.size(24.dp)
                )
            }

            // Play / Pause
            FilledIconButton(
                onClick = onToggle,
                enabled = !state.isFinished,
                modifier = Modifier.size(72.dp),
                shape = CircleShape,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = if (state.isFinished) ButtonDisabledBg else Primary,
                    contentColor = if (state.isFinished) ButtonDisabledText else Color.White,
                    disabledContainerColor = ButtonDisabledBg,
                    disabledContentColor = ButtonDisabledText
                )
            ) {
                Icon(
                    painter = painterResource(
                        if (state.isRunning) android.R.drawable.ic_media_pause
                        else android.R.drawable.ic_media_play
                    ),
                    contentDescription = if (state.isRunning) "일시정지" else "재생",
                    modifier = Modifier.size(32.dp)
                )
            }

            // Next
            FilledIconButton(
                onClick = onNext,
                modifier = Modifier.size(56.dp),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = ColorSurface,
                    contentColor = ColorTextPrimary
                )
            ) {
                Icon(
                    painter = painterResource(android.R.drawable.ic_media_next),
                    contentDescription = "다음 페이즈",
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        Spacer(Modifier.height(24.dp))
    }
}

private fun formatTime(totalSeconds: Int): String {
    val m = totalSeconds / 60
    val s = totalSeconds % 60
    return "%02d:%02d".format(m, s)
}
