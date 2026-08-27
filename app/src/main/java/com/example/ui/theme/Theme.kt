package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    primaryContainer = SurfaceDarkNavy,
    onPrimaryContainer = CyanAccent,
    secondary = CyanAccent,
    onSecondary = Color.Black,
    secondaryContainer = SurfaceCard,
    onSecondaryContainer = Color.White,
    tertiary = EmeraldSuccess,
    onTertiary = Color.Black,
    background = BgDarkNavy,
    onBackground = TextPrimary,
    surface = BgDarkNavyElevated,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceCard,
    onSurfaceVariant = TextSecondary,
    outline = SurfaceCardBorder,
    outlineVariant = SurfaceCardBorderGlow,
    error = RedAccent,
    onError = Color.White
)

@Composable
fun OgWebCloudTheme(
    darkTheme: Boolean = true, // Default to stunning dark theme matching design
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
