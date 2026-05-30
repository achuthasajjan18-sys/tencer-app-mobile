package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

@Composable
fun TensorTraceTheme(content: @Composable () -> Unit) {
    val darkColorScheme = darkColorScheme(
        primary = BrandGreen,
        background = BrandDark,
        surface = BrandCard,
        onBackground = BrandWhite,
        onSurface = BrandWhite,
        outline = BrandBorder,
    )
    MaterialTheme(
        colorScheme = darkColorScheme,
        typography = TensorTraceTypography,
        content = content
    )
}
