package com.example.waterme.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightNatureColors = lightColorScheme(
    primary = Color(0xFF2E6B38),           // Xanh lá đậm chủ đạo
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFB1F4B4),  // Xanh bạc hà nhạt cho điểm nhấn
    onPrimaryContainer = Color(0xFF002107),
    secondary = Color(0xFF516350),
    surfaceVariant = Color(0xFFE8F3E8),    // Nền thẻ Card xanh nhạt dịu mắt
    onSurfaceVariant = Color(0xFF253426),
    background = Color(0xFFF6FBF4),        // Nền màn hình trắng ngả xanh nhẹ
    surface = Color(0xFFF6FBF4)
)

private val DarkNatureColors = darkColorScheme(
    primary = Color(0xFF96D79A),
    onPrimary = Color(0xFF003911),
    primaryContainer = Color(0xFF135222),
    onPrimaryContainer = Color(0xFFB1F4B4),
    secondary = Color(0xFFB8CCB6),
    surfaceVariant = Color(0xFF233024),
    onSurfaceVariant = Color(0xFFC2D5C0),
    background = Color(0xFF101510),
    surface = Color(0xFF101510)
)

@Composable
fun WaterMeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkNatureColors else LightNatureColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}