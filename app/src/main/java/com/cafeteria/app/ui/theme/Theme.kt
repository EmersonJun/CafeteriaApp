package com.cafeteria.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = CopperGold,
    onPrimary = DeepCharcoal,
    primaryContainer = RichEspresso,
    onPrimaryContainer = CreamyLatte,

    secondary = VibrantAmber,
    onSecondary = DeepCharcoal,
    secondaryContainer = DeepCoffee,
    onSecondaryContainer = SoftCream,

    tertiary = WarmChestnut,
    onTertiary = SoftCream,

    background = DeepCharcoal,
    onBackground = SoftCream,

    surface = RichEspresso,
    onSurface = CreamyLatte,

    surfaceVariant = DeepCoffee,
    onSurfaceVariant = CreamyLatte,

    error = Color(0xFFCF6679),
    onError = Color(0xFF1A1A1D),
)

private val LightColorScheme = lightColorScheme(
    primary = WarmChestnut,
    onPrimary = SoftCream,
    primaryContainer = CreamyLatte,
    onPrimaryContainer = DeepCharcoal,

    secondary = CopperGold,
    onSecondary = SoftCream,
    secondaryContainer = VibrantAmber,
    onSecondaryContainer = DeepCharcoal,

    tertiary = DeepCoffee,
    onTertiary = SoftCream,

    background = SoftCream,
    onBackground = DeepCharcoal,

    surface = CreamyLatte,
    onSurface = DeepCharcoal,

    surfaceVariant = CreamyLatte,
    onSurfaceVariant = RichEspresso,

    error = Color(0xFFB3261E),
    onError = Color(0xFFFFFFFF),
)

@Composable
fun CafeteriaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}