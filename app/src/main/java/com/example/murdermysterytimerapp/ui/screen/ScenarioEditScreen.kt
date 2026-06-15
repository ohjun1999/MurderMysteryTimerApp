package com.example.murdermysterytimerapp.ui.screen

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.murdermysterytimerapp.data.model.Phase
import com.example.murdermysterytimerapp.data.model.Scenario
import com.example.murdermysterytimerapp.ui.theme.BgGray
import com.example.murdermysterytimerapp.ui.theme.ColorBorder
import com.example.murdermysterytimerapp.ui.theme.ColorEndOp
import com.example.murdermysterytimerapp.ui.theme.ColorTextPrimary
import com.example.murdermysterytimerapp.ui.theme.ColorTextSecondary
import com.example.murdermysterytimerapp.ui.theme.Primary
import com.example.murdermysterytimerapp.ui.theme.TRPTypography
import com.example.murdermysterytimerapp.viewmodel.ScenarioViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScenarioEditScreen(
    scenarioId: String?,
    viewModel: ScenarioViewModel,
    onNavigateBack: () -> Unit
) {
    var scenario by remember { mutableStateOf(Scenario()) }
    val scope = rememberCoroutineScope()
    var pendingAudioIndex by remember { mutableIntStateOf(-1) }

    LaunchedEffect(scenarioId) {
        if (scenarioId != null) {
            viewModel.getScenario(scenarioId)?.let { scenario = it }
        }
    }

    // Permission launcher for audio access
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { /* handled after audio pick */ }

    // Audio file picker
    val audioPickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null && pendingAudioIndex >= 0) {
            val updated = scenario.phases.toMutableList()
            updated[pendingAudioIndex] = updated[pendingAudioIndex].copy(audioUri = uri.toString())
            scenario = scenario.copy(phases = updated)
            pendingAudioIndex = -1
        }
    }

    fun pickAudio(index: Int) {
        pendingAudioIndex = index
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(Manifest.permission.READ_MEDIA_AUDIO)
        } else {
            permissionLauncher.launch(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
        audioPickerLauncher.launch("audio/*")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (scenarioId == null) "새 시나리오" else "시나리오 편집",
                        style = TRPTypography.Title1Bold,
                        color = ColorTextPrimary
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "뒤로")
                    }
                },
                actions = {
                    TextButton(
                        onClick = {
                            scope.launch {
                                viewModel.saveScenario(scenario)
                                onNavigateBack()
                            }
                        }
                    ) {
                        Text("저장", style = TRPTypography.Body1NormalMedium, color = Primary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = BgGray
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .imePadding(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // ── Scenario name ──────────────────────────────────────────────
            item {
                SectionCard {
                    Text("시나리오 이름", style = TRPTypography.Label1NormalMedium, color = ColorTextSecondary)
                    Spacer(Modifier.height(8.dp))
                    AppTextField(
                        value = scenario.name,
                        onValueChange = { scenario = scenario.copy(name = it) },
                        placeholder = "예) 저택의 비밀",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // ── Phase header ───────────────────────────────────────────────
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "페이즈 목록 (${scenario.phases.size})",
                        style = TRPTypography.Label1NormalMedium,
                        color = ColorTextSecondary
                    )
                    TextButton(
                        onClick = {
                            scenario = scenario.copy(phases = scenario.phases + Phase())
                        }
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = Primary, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("페이즈 추가", style = TRPTypography.Label1NormalMedium, color = Primary)
                    }
                }
            }

            // ── Phase items ────────────────────────────────────────────────
            itemsIndexed(scenario.phases, key = { _, phase -> phase.id }) { index, phase ->
                PhaseCard(
                    index = index,
                    phase = phase,
                    total = scenario.phases.size,
                    onUpdate = { updated ->
                        val list = scenario.phases.toMutableList()
                        list[index] = updated
                        scenario = scenario.copy(phases = list)
                    },
                    onDelete = {
                        scenario = scenario.copy(
                            phases = scenario.phases.toMutableList().also { it.removeAt(index) }
                        )
                    },
                    onMoveUp = {
                        if (index > 0) {
                            val list = scenario.phases.toMutableList()
                            val tmp = list[index]; list[index] = list[index - 1]; list[index - 1] = tmp
                            scenario = scenario.copy(phases = list)
                        }
                    },
                    onMoveDown = {
                        if (index < scenario.phases.size - 1) {
                            val list = scenario.phases.toMutableList()
                            val tmp = list[index]; list[index] = list[index + 1]; list[index + 1] = tmp
                            scenario = scenario.copy(phases = list)
                        }
                    },
                    onPickAudio = { pickAudio(index) }
                )
            }

            // ── Save button ────────────────────────────────────────────────
            item {
                Spacer(Modifier.height(4.dp))
                Button(
                    onClick = {
                        scope.launch {
                            viewModel.saveScenario(scenario)
                            onNavigateBack()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Primary,
                        contentColor = Color.White
                    )
                ) {
                    Text("저장하기", style = TRPTypography.Body1NormalMedium)
                }
            }
        }
    }
}

@Composable
private fun PhaseCard(
    index: Int,
    phase: Phase,
    total: Int,
    onUpdate: (Phase) -> Unit,
    onDelete: () -> Unit,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
    onPickAudio: () -> Unit
) {
    val minutes = phase.durationSeconds / 60
    val seconds = phase.durationSeconds % 60

    SectionCard {
        // Header row: index + reorder + delete
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "페이즈 ${index + 1}",
                style = TRPTypography.Label1NormalMedium,
                color = Primary
            )
            Spacer(Modifier.weight(1f))
            IconButton(onClick = onMoveUp, enabled = index > 0, modifier = Modifier.size(32.dp)) {
                Icon(Icons.Default.KeyboardArrowUp, contentDescription = "위로", tint = if (index > 0) ColorTextSecondary else ColorBorder)
            }
            IconButton(onClick = onMoveDown, enabled = index < total - 1, modifier = Modifier.size(32.dp)) {
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = "아래로", tint = if (index < total - 1) ColorTextSecondary else ColorBorder)
            }
            IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                Icon(Icons.Default.Delete, contentDescription = "삭제", tint = ColorEndOp)
            }
        }

        Spacer(Modifier.height(8.dp))
        HorizontalDivider(color = ColorBorder)
        Spacer(Modifier.height(12.dp))

        // Phase name
        Text("페이즈 이름", style = TRPTypography.Caption1Regular, color = ColorTextSecondary)
        Spacer(Modifier.height(4.dp))
        AppTextField(
            value = phase.name,
            onValueChange = { onUpdate(phase.copy(name = it)) },
            placeholder = "예) 추리 시간",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        // Duration
        Text("진행 시간", style = TRPTypography.Caption1Regular, color = ColorTextSecondary)
        Spacer(Modifier.height(4.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            AppTextField(
                value = if (minutes == 0) "" else minutes.toString(),
                onValueChange = { v ->
                    val m = v.toIntOrNull() ?: 0
                    onUpdate(phase.copy(durationSeconds = m * 60 + seconds))
                },
                placeholder = "0",
                keyboardType = KeyboardType.Number,
                modifier = Modifier.weight(1f)
            )
            Text("분", style = TRPTypography.Body1NormalRegular, color = ColorTextPrimary)
            AppTextField(
                value = if (seconds == 0) "" else seconds.toString(),
                onValueChange = { v ->
                    val s = (v.toIntOrNull() ?: 0).coerceIn(0, 59)
                    onUpdate(phase.copy(durationSeconds = minutes * 60 + s))
                },
                placeholder = "0",
                keyboardType = KeyboardType.Number,
                modifier = Modifier.weight(1f)
            )
            Text("초", style = TRPTypography.Body1NormalRegular, color = ColorTextPrimary)
        }

        Spacer(Modifier.height(12.dp))

        // Audio
        Text("BGM / 효과음", style = TRPTypography.Caption1Regular, color = ColorTextSecondary)
        Spacer(Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Text(
                text = phase.audioUri?.substringAfterLast('/') ?: "선택 안 됨",
                style = TRPTypography.Caption1Regular,
                color = if (phase.audioUri != null) ColorTextPrimary else ColorTextSecondary,
                modifier = Modifier.weight(1f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.width(8.dp))
            OutlinedButton(
                onClick = onPickAudio,
                shape = RoundedCornerShape(8.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, ColorBorder),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text("선택", style = TRPTypography.Label1NormalMedium, color = Primary)
            }
            if (phase.audioUri != null) {
                Spacer(Modifier.width(4.dp))
                TextButton(
                    onClick = { onUpdate(phase.copy(audioUri = null)) },
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp)
                ) {
                    Text("제거", style = TRPTypography.Label1NormalMedium, color = ColorEndOp)
                }
            }
        }
    }
}

@Composable
private fun SectionCard(content: @Composable ColumnScope.() -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(12.dp))
            .border(1.dp, ColorBorder, RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Column(content = content)
    }
}

@Composable
private fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(placeholder, style = TRPTypography.Body1NormalRegular, color = ColorTextSecondary)
        },
        textStyle = TRPTypography.Body1NormalRegular,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = RoundedCornerShape(8.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Primary,
            unfocusedBorderColor = ColorBorder,
            focusedTextColor = ColorTextPrimary,
            unfocusedTextColor = ColorTextPrimary
        ),
        modifier = modifier
    )
}
