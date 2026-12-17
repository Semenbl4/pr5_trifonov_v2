package com.example.pr5_trifonov.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Своя палитра для продуктового магазина
val FreshGreen = Color(0xFF2E7D32)
val WarmOrange = Color(0xFFEF6C00)
val LightCream = Color(0xFFF9FBE7)
val DarkSurface = Color(0xFF1B1F1B)

val LightStoreColors = lightColorScheme(
    primary = FreshGreen,
    secondary = WarmOrange,
    background = LightCream,
    surface = Color.White
)

val DarkStoreColors = darkColorScheme(
    primary = Color(0xFF81C784),
    secondary = Color(0xFFFFB74D),
    background = DarkSurface,
    surface = Color(0xFF262B26)
)

// Класс со стилями текста
object AppStyles {
    val CardTitle = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    )
    val PriceTag = TextStyle(
        fontSize = 18.sp,
        fontWeight = FontWeight.SemiBold,
        color = WarmOrange
    )
    val DetailLabel = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal
    )
}