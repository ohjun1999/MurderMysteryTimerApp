package com.example.murdermysterytimerapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColorScheme = lightColorScheme(
    primary          = Primary,
    onPrimary        = Color.White,
    primaryContainer = ButtonDisabledBg,
    onPrimaryContainer = PrimaryDark,
    secondary        = PrimaryDark,
    onSecondary      = Color.White,
    background       = BgScreen,
    onBackground     = ColorTextPrimary,
    surface          = ColorSurface,
    onSurface        = ColorTextPrimary,
    surfaceVariant   = BgGray,
    onSurfaceVariant = ColorTextSecondary,
    outline          = ColorBorder,
    error            = ColorEndOp,
    onError          = Color.White
)

@Composable
fun MurderMysteryTimerAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography  = Typography,
        content     = content
    )
}