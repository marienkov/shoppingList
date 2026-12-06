package com.marvol.shoppinglist.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class AppColors(
    val bg: Color,
    val surface: Color,
    val surfaceAlt: Color,
    val accent: Color,
    val onAccent: Color,
    val newHighlight: Color,
    val danger: Color,
    val text: Color,
    val textMuted: Color,
    val line: Color
)

val LightAppColors = AppColors(
    bg = Color(0xFFFBFAF7),
    surface = Color(0xFFFFFFFF),
    surfaceAlt = Color(0xFFEEF3EF),
    accent = Color(0xFF2F6B4F),
    onAccent = Color(0xFFFFFFFF),
    newHighlight = Color(0xFFE6F1EA),
    danger = Color(0xFFA23B2A),
    text = Color(0xFF1D2420),
    textMuted = Color(0xFF5F6A64),
    line = Color(0xFFE2E0D8)
)

val DarkAppColors = AppColors(
    bg = Color(0xFF111412),
    surface = Color(0xFF1A1C1A),
    surfaceAlt = Color(0xFF222623),
    accent = Color(0xFF7CBD99),
    onAccent = Color(0xFF111412),
    newHighlight = Color(0xFF1E2E24),
    danger = Color(0xFFE57373),
    text = Color(0xFFE2E3DE),
    textMuted = Color(0xFFA0ABA4),
    line = Color(0xFF343B37)
)
