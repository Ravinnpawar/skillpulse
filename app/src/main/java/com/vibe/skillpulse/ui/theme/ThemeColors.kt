package com.vibe.skillpulse.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class ThemeColors(
    val backgroundPrimary: Color,
    val backgroundSecondary: Color,
    val backgroundTertiary: Color,
    val surfacePrimary: Color,
    val surfaceSecondary: Color,
    val surfaceTertiary: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val primary: Color = PrimaryBlue,
    val secondary: Color = SecondaryBlue,
    val accent: Color = AccentPurple,
    val success: Color = SuccessGreen,
    val warning: Color = WarningOrange,
    val error: Color = ErrorRed,
    val xpGold: Color = XpGold
)

val LocalThemeColors = staticCompositionLocalOf {
    ThemeColors(
        backgroundPrimary = DarkBackgroundPrimary,
        backgroundSecondary = DarkBackgroundSecondary,
        backgroundTertiary = DarkBackgroundTertiary,
        surfacePrimary = DarkSurfacePrimary,
        surfaceSecondary = DarkSurfaceSecondary,
        surfaceTertiary = DarkSurfaceTertiary,
        textPrimary = DarkTextPrimary,
        textSecondary = DarkTextSecondary,
        textTertiary = DarkTextTertiary
    )
}

@Composable
@ReadOnlyComposable
fun themeColors(): ThemeColors = LocalThemeColors.current

@Composable
fun ProvideThemeColors(
    isDarkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colors = if (isDarkTheme) {
        ThemeColors(
            backgroundPrimary = DarkBackgroundPrimary,
            backgroundSecondary = DarkBackgroundSecondary,
            backgroundTertiary = DarkBackgroundTertiary,
            surfacePrimary = DarkSurfacePrimary,
            surfaceSecondary = DarkSurfaceSecondary,
            surfaceTertiary = DarkSurfaceTertiary,
            textPrimary = DarkTextPrimary,
            textSecondary = DarkTextSecondary,
            textTertiary = DarkTextTertiary
        )
    } else {
        ThemeColors(
            backgroundPrimary = LightBackgroundPrimary,
            backgroundSecondary = LightBackgroundSecondary,
            backgroundTertiary = LightBackgroundTertiary,
            surfacePrimary = LightSurfacePrimary,
            surfaceSecondary = LightSurfaceSecondary,
            surfaceTertiary = LightSurfaceTertiary,
            textPrimary = LightTextPrimary,
            textSecondary = LightTextSecondary,
            textTertiary = LightTextTertiary
        )
    }

    CompositionLocalProvider(LocalThemeColors provides colors) {
        content()
    }
}
