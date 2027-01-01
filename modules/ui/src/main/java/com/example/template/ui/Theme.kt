package com.example.template.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource

private val light =
    lightColorScheme(
        primary = Color(0xFF5148DA),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFE8E6FF),
        onPrimaryContainer = Color(0xFF4439C5),
        onBackground = Color(0xFF191B2C),
        surface = Color.White,
        onSurface = Color(0xFF191B2C),
        onSurfaceVariant = Color(0xFF60647B),
        outlineVariant = Color(0xFFDFE1EB),
    )

private val dark =
    darkColorScheme(
        primary = Color(0xFFBCB7FF),
        onPrimary = Color(0xFF221975),
        primaryContainer = Color(0xFF393377),
        onPrimaryContainer = Color(0xFFE4E1FF),
        onBackground = Color(0xFFEEEFF8),
        surface = Color(0xFF20222F),
        onSurface = Color(0xFFEEEFF8),
        onSurfaceVariant = Color(0xFFB2B6CA),
        outlineVariant = Color(0xFF383B4F),
    )

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val colors = if (isSystemInDarkTheme()) dark else light
    MaterialTheme(
        colorScheme = colors.copy(background = colorResource(R.color.window_surface)),
        content = content,
    )
}
