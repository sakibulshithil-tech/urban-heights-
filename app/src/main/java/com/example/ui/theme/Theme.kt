package com.example.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = RoyalBlueLight,
    onPrimary = PureWhite,
    primaryContainer = RoyalBlueDark,
    onPrimaryContainer = PureWhite,
    secondary = LuxuryGold,
    onSecondary = ObsidianBlack,
    secondaryContainer = LuxuryGoldDark,
    onSecondaryContainer = PureWhite,
    background = ObsidianBlack,
    onBackground = PureWhite,
    surface = DarkSurface,
    onSurface = PureWhite,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = NeutralGrayLight,
    error = CrimsonError
)

private val LightColorScheme = lightColorScheme(
    primary = RoyalBluePrimary,
    onPrimary = PureWhite,
    primaryContainer = RoyalBlueLight,
    onPrimaryContainer = PureWhite,
    secondary = LuxuryGold,
    onSecondary = ObsidianBlack,
    secondaryContainer = LuxuryGoldLight,
    onSecondaryContainer = TextDarkPrimary,
    background = OffWhiteSurface,
    onBackground = TextDarkPrimary,
    surface = PureWhite,
    onSurface = TextDarkPrimary,
    surfaceVariant = OffWhiteSurface,
    onSurfaceVariant = TextDarkSecondary,
    error = CrimsonError
)

@Composable
fun UrbanHeightsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = UrbanHeightsTypography,
        content = content
    )
}
