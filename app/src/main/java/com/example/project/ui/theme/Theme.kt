package com.example.project.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView

private val LightColorScheme = lightColorScheme(
    primary = AirbnbRed,
    onPrimary = Color.White,
    secondary = AirbnbDarkText,
    onSecondary = Color.White,
    tertiary = AirbnbGrayText,
    background = Color.White,
    onBackground = AirbnbDarkText,
    surface = Color.White,
    onSurface = AirbnbDarkText,
    surfaceVariant = AirbnbLightGray,
    outline = AirbnbBorderGray
)

private val DarkColorScheme = darkColorScheme(
    primary = AirbnbRed,
    onPrimary = Color.White,
    secondary = Color.White,
    onSecondary = AirbnbDarkText,
    tertiary = AirbnbGrayText,
    background = Color(0xFF121212),
    onBackground = Color.White,
    surface = Color(0xFF1E1E1E),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF2C2C2C),
    outline = Color(0xFF444444)
)

@Composable
fun ProjectTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        (view.context as? Activity)?.window?.statusBarColor = colorScheme.background.toArgb()
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}