package com.example.quiz3_haykelmartinez_1095303244.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary   = Cyan80,
    secondary = Green80,
    background = Dark80,
    surface    = Dark40
)

private val LightColorScheme = lightColorScheme(
    primary   = Cyan40,
    secondary = Green40,
)

@Composable
fun Quiz3_HaykelMartinez_1095303244Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = Typography,
        content     = content
    )
}