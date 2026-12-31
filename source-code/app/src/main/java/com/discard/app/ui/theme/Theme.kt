package com.discard.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = SafetyOrange,
    onPrimary = DarkNavyBackground,
    primaryContainer = DarkNavySurfaceVariant,
    onPrimaryContainer = PureWhite,
    secondary = SafetyGreen,
    onSecondary = DarkNavyBackground,
    secondaryContainer = SafetyGreenContainer,
    onSecondaryContainer = PureWhite,
    error = EmergencyRed,
    onError = PureWhite,
    errorContainer = EmergencyRedContainer,
    onErrorContainer = LightGrey,
    background = DarkNavyBackground,
    onBackground = PureWhite,
    surface = DarkNavySurface,
    onSurface = PureWhite,
    surfaceVariant = DarkNavySurfaceVariant,
    onSurfaceVariant = LightGrey
)

private val LightColorScheme = lightColorScheme(
    primary = DarkNavySurface,
    onPrimary = PureWhite,
    primaryContainer = LightSurfaceVariant,
    onPrimaryContainer = DarkNavyBackground,
    secondary = SafetyGreen,
    onSecondary = PureWhite,
    secondaryContainer = SafetyGreenLightContainer,
    onSecondaryContainer = LightOnSurface,
    error = EmergencyRed,
    onError = PureWhite,
    errorContainer = EmergencyRedLightContainer,
    onErrorContainer = LightOnSurface,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant
)

@Composable
fun DiscardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = DiscardTypography,
        content = content
    )
}
