package com.example.heritageguardai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val HeritageLightColorScheme = lightColorScheme(
    primary = HgGold,
    onPrimary = HgInk,
    primaryContainer = HgGoldSoft,
    onPrimaryContainer = HgBronzeDark,
    secondary = HgBronze,
    onSecondary = Color.White,
    secondaryContainer = HgCreamSurface,
    onSecondaryContainer = HgInk,
    tertiary = HgStableDot,
    onTertiary = Color.White,
    tertiaryContainer = HgStableBg,
    onTertiaryContainer = HgStableText,
    background = HgIvory,
    onBackground = HgInk,
    surface = HgCardWhite,
    onSurface = HgInk,
    surfaceVariant = HgCreamSurface,
    onSurfaceVariant = HgSlate,
    outline = HgBorder,
    outlineVariant = HgDivider,
    error = HgAlertText,
    onError = Color.White,
    errorContainer = HgAlertBg,
    onErrorContainer = HgAlertText
)

private val HeritageDarkColorScheme = darkColorScheme(
    primary = HgGold,
    onPrimary = HgInk,
    primaryContainer = Color(0xFF423210),
    onPrimaryContainer = HgGoldSoft,
    secondary = Color(0xFFD6B56A),
    onSecondary = HgInk,
    secondaryContainer = HgDarkSurface,
    onSecondaryContainer = HgDarkText,
    tertiary = Color(0xFF63AD7D),
    onTertiary = Color(0xFF0A2A16),
    tertiaryContainer = Color(0xFF1D3B27),
    onTertiaryContainer = HgStableBg,
    background = HgDarkBg,
    onBackground = HgDarkText,
    surface = HgDarkCard,
    onSurface = HgDarkText,
    surfaceVariant = HgDarkSurface,
    onSurfaceVariant = HgDarkTextMuted,
    outline = HgDarkBorder,
    outlineVariant = Color(0xFF312A21),
    error = Color(0xFFE99A8D),
    onError = Color(0xFF4B140B),
    errorContainer = Color(0xFF5D231A),
    onErrorContainer = HgAlertBg
)

@Composable
fun HeritageGuardAITheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) HeritageDarkColorScheme else HeritageLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = HeritageShapes,
        content = content
    )
}
