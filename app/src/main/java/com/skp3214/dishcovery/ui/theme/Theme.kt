package com.skp3214.dishcovery.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = PinkDark,
    onPrimary = Color.Black,
    primaryContainer = PinkDarkDark,
    onPrimaryContainer = PinkDarkLight,

    secondary = RedAccentDark,
    onSecondary = Color.Black,
    secondaryContainer = DarkCardBackground,
    onSecondaryContainer = PinkDarkLight,

    tertiary = PinkDarkLight,
    onTertiary = Color.Black,

    background = DarkBackground,
    onBackground = TextPrimaryDark,

    surface = DarkSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = DarkCardBackground,
    onSurfaceVariant = TextSecondaryDark,

    error = RedAccentDark,
    onError = Color.Black,

    outline = PinkDark,
    outlineVariant = PinkDarkDark
)

private val LightColorScheme = lightColorScheme(
    primary = PinkPrimary,
    onPrimary = Color.White,
    primaryContainer = PinkPrimaryLight,
    onPrimaryContainer = PinkPrimaryDark,

    secondary = RedAccent,
    onSecondary = Color.White,
    secondaryContainer = LightCardBackground,
    onSecondaryContainer = PinkPrimaryDark,

    tertiary = PinkPrimaryLight,
    onTertiary = Color.White,

    background = LightBackground,
    onBackground = TextPrimaryLight,

    surface = LightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = LightCardBackground,
    onSurfaceVariant = TextSecondaryLight,

    error = RedAccent,
    onError = Color.White,

    outline = PinkPrimary,
    outlineVariant = PinkPrimaryLight
)

@Composable
fun DishCoveryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is disabled to use custom pink-red theme
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}