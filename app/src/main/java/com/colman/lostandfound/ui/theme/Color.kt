package com.colman.lostandfound.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * The light colours come from the wireframe. secondary is its blue, for the checkboxes and the
 * lines of the form. surfaceContainer is the top bar and surfaceContainerHighest is the buttons.
 */
val LightColors = lightColorScheme(
    primary = Color(0xFF2F5B6B),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFF3AA9C9),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF222222),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF222222),
    onSurfaceVariant = Color(0xFF555555),
    surfaceContainer = Color(0xFFE9E9E9),
    surfaceContainerHigh = Color(0xFFF5F5F5),
    surfaceContainerHighest = Color(0xFFE3E3E3),
    outline = Color(0xFF333333),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
)

val DarkColors = darkColorScheme(
    primary = Color(0xFFA9CFDD),
    onPrimary = Color(0xFF12323D),
    secondary = Color(0xFF5CC3E0),
    background = Color(0xFF121212),
    onBackground = Color(0xFFE6E6E6),
    surface = Color(0xFF121212),
    onSurface = Color(0xFFE6E6E6),
    onSurfaceVariant = Color(0xFFB8B8B8),
    surfaceContainer = Color(0xFF242424),
    surfaceContainerHigh = Color(0xFF2A2A2A),
    surfaceContainerHighest = Color(0xFF333333),
    outline = Color(0xFF9A9A9A),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
)
