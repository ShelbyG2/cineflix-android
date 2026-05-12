package com.shelbyg2.cineflix.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val NetflixDarkColorScheme = darkColorScheme(
    primary = NetflixRed,
    onPrimary = NetflixLightGrey,
    primaryContainer = NetflixRedAccent,
    onPrimaryContainer = NetflixLightGrey,
    secondary = NetflixDarkGrey,
    onSecondary = NetflixLightGrey,
    tertiary = NetflixGold,
    onTertiary = NetflixDarkBackground,
    background = NetflixDarkBackground,
    onBackground = NetflixLightGrey,
    surface = NetflixDarkSurface,
    onSurface = NetflixLightGrey,
    surfaceVariant = NetflixDarkCard,
    onSurfaceVariant = NetflixDarkGrey,
    outline = NetflixDarkGrey,
    error = NetflixRed,
    onError = NetflixDarkBackground
)

private val LightColorScheme = lightColorScheme(
    primary = NetflixRed,
    secondary = NetflixDarkGrey,
    tertiary = NetflixGold
)

@Composable
fun CineFlixTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> NetflixDarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}