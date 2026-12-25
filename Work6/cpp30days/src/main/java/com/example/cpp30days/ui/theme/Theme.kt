package com.example.cpp30days.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val LightColors = lightColorScheme(
    primary = Color(0xFF00599C), onPrimary = Color.White,
    primaryContainer = Color(0xFFD4E6FF), onPrimaryContainer = Color(0xFF001C38),
    secondary = Color(0xFF006A6A), secondaryContainer = Color(0xFFBCECEB),
    background = Color(0xFFF6F9FF), onBackground = Color(0xFF171C22),
    surface = Color(0xFFF6F9FF), onSurface = Color(0xFF171C22),
    surfaceVariant = Color(0xFFDFE6F0), onSurfaceVariant = Color(0xFF434A54)
)
private val DarkColors = darkColorScheme(
    primary = Color(0xFFA6C8FF), onPrimary = Color(0xFF00305E),
    primaryContainer = Color(0xFF004785), onPrimaryContainer = Color(0xFFD4E6FF),
    secondary = Color(0xFF81D5D4), secondaryContainer = Color(0xFF004F4F),
    background = Color(0xFF10141A), onBackground = Color(0xFFE1E6EE),
    surface = Color(0xFF10141A), onSurface = Color(0xFFE1E6EE),
    surfaceVariant = Color(0xFF28303B), onSurfaceVariant = Color(0xFFC3CBD6)
)
private val CppTypography = Typography(
    headlineSmall = TextStyle(fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 30.sp),
    bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 24.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.Medium, fontSize = 14.sp)
)
private val CppShapes = Shapes(medium = RoundedCornerShape(16.dp), large = RoundedCornerShape(20.dp))

@Composable
fun CppTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    // Палитру выбираем по режиму системы, а шрифты и формы общие для обеих тем.
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = CppTypography,
        shapes = CppShapes,
        content = content
    )
}
