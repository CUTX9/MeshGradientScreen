package com.example.meshgradient.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF9B59FF),
    secondary = Color(0xFF7B2FBE),
    tertiary = Color(0xFF5B0EFF),
    background = Color(0xFF12003A),
    surface = Color(0xFF1A0A3A),
)

@Composable
fun MeshGradientTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}
