package com.example.ternakku.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val TernakColorScheme = lightColorScheme(
    primary = GreenPrimary,
    onPrimary = Color.White,

    secondary = GreenSecondary,
    onSecondary = Color.White,

    primaryContainer = GreenLight,
    onPrimaryContainer = GreenDark,

    background = CreamBackground,
    onBackground = TextPrimary,

    surface = WhiteSurface,
    onSurface = TextPrimary,

    surfaceVariant = GreenLight,
    onSurfaceVariant = TextSecondary,

    outline = BorderColor,
    error = ErrorRed
)

@Composable
fun TernakKUTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = TernakColorScheme,
        typography = Typography,
        content = content
    )
}