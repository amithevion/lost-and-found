package com.colman.lostandfound.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val Default = Typography()

/** The text sizes of the wireframe. Every other style stays as Material has it. */
val AppTypography = Typography(
    titleLarge = Default.titleLarge.copy(fontSize = 20.sp),
    titleMedium = Default.titleMedium.copy(fontSize = 20.sp, fontWeight = FontWeight.Normal),
    bodyLarge = Default.bodyLarge.copy(fontSize = 18.sp, letterSpacing = 0.sp),
    labelLarge = Default.labelLarge.copy(fontWeight = FontWeight.Normal),
)
