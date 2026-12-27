package com.colman.lostandfound.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * The colours of the wireframe, each in the role that its component asks for:
 * - surface: the grey top bar. background: the white screen.
 * - primaryContainer: the + button. secondaryContainer: the other buttons.
 * - surfaceContainerHighest: the inside of a text field, white like the screen.
 * - onSurfaceVariant: the blue line under a field and the frame of an empty checkbox.
 * - primary: a ticked checkbox and the field that has the focus.
 */
val LightColors = lightColorScheme(
    primary = Color(0xFF3AA9C9),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE3E3E3),
    onPrimaryContainer = Color(0xFF222222),
    secondary = Color(0xFF555555),
    secondaryContainer = Color(0xFFE3E3E3),
    onSecondaryContainer = Color(0xFF222222),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF222222),
    surface = Color(0xFFE9E9E9),
    onSurface = Color(0xFF222222),
    onSurfaceVariant = Color(0xFF3AA9C9),
    surfaceContainerHigh = Color(0xFFF5F5F5),
    surfaceContainerHighest = Color(0xFFFFFFFF),
    outline = Color(0xFF333333),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
)

val DarkColors = darkColorScheme(
    primary = Color(0xFF5CC3E0),
    onPrimary = Color(0xFF121212),
    primaryContainer = Color(0xFF333333),
    onPrimaryContainer = Color(0xFFE6E6E6),
    secondary = Color(0xFFB8B8B8),
    secondaryContainer = Color(0xFF333333),
    onSecondaryContainer = Color(0xFFE6E6E6),
    background = Color(0xFF121212),
    onBackground = Color(0xFFE6E6E6),
    surface = Color(0xFF242424),
    onSurface = Color(0xFFE6E6E6),
    onSurfaceVariant = Color(0xFF5CC3E0),
    surfaceContainerHigh = Color(0xFF2A2A2A),
    surfaceContainerHighest = Color(0xFF121212),
    outline = Color(0xFF9A9A9A),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
)
