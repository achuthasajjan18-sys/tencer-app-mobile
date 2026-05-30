package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val displayFont = FontFamily.SansSerif
val bodyFont = FontFamily.SansSerif
val monoFont = FontFamily.Monospace

val TensorTraceTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = displayFont,
        fontSize = 30.sp,
        fontWeight = FontWeight.ExtraBold,
        color = BrandWhite
    ),
    headlineMedium = TextStyle(
        fontFamily = displayFont,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = BrandWhite
    ),
    bodyLarge = TextStyle(
        fontFamily = bodyFont,
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal,
        color = BrandWhite
    ),
    bodyMedium = TextStyle(
        fontFamily = bodyFont,
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        color = BrandMuted
    ),
    labelSmall = TextStyle(
        fontFamily = monoFont,
        fontSize = 11.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 0.5.sp,
        color = BrandMutedLight
    )
)
