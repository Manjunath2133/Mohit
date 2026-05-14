package com.example.arogyasahaya.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// High contrast default theme (dark background, bright accents)
private val HighContrastColorScheme = darkColorScheme(
    primary = BrightYellow,
    onPrimary = HighContrastBlack,
    secondary = NavyLight,
    onSecondary = HighContrastWhite,
    tertiary = AlertRed,
    onTertiary = HighContrastWhite,
    background = NavyDark,
    onBackground = HighContrastWhite,
    surface = NavyLight,
    onSurface = HighContrastWhite,
    error = AlertRed,
    onError = HighContrastWhite
)

@Composable
fun ArogyaSahayaTheme(
    darkTheme: Boolean = true, // Force dark high-contrast mode for simplicity and readability
    content: @Composable () -> Unit
) {
    val colorScheme = HighContrastColorScheme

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
        typography = Typography,
        content = content
    )
}
