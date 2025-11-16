package com.utp.hackaton.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

object AppColors {
    // 🎨 Paleta principal (matices suaves y modernos)
    val primary = Color(0xFF4FB3B0)           // Turquesa con un toque más saturado
    val onPrimary = Color.White               // Contraste claro
    val background = Color(0xFFF5F7F9)        // Blanco grisáceo con un toque azulado
    val surface = Color(0xFFFFFFFF)           // Fondo de tarjetas, limpio
    val surfaceVariant = Color(0xFFE8EBEE)    // Fondo de navegación y sombras suaves
    val textPrimary = Color(0xFF202325)       // Gris carbón suave (no negro puro)
    val textSecondary = Color(0xFF5B5E60)     // Gris medio con un leve tinte azul
    val textTertiary = Color(0xFF9AA0A6)      // Gris tenue para detalles
    val iconSecondary = Color(0xFF70757A)     // Gris metálico para íconos
    val error = Color(0xFFE57373)             // Rojo pastel

    // 🌫️ Gradiente sutil con profundidad, de arriba hacia abajo
    val atmosphericGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF9FAFB),                // Casi blanco
            Color(0xFFEFF3F5),                // Gris azulado claro
            Color(0xFFDCEDEE)                 // Turquesa grisáceo pálido (toque de matiz)
        )
    )
}
//private val DarkColorScheme = darkColorScheme(
//    primary = Purple80,
//    secondary = PurpleGrey80,
//    tertiary = Pink80
//)
//
//private val LightColorScheme = lightColorScheme(
//    primary = Purple40,
//    secondary = PurpleGrey40,
//    tertiary = Pink40
//
//    /* Other default colors to override
//    background = Color(0xFFFFFBFE),
//    surface = Color(0xFFFFFBFE),
//    onPrimary = Color.White,
//    onSecondary = Color.White,
//    onTertiary = Color.White,
//    onBackground = Color(0xFF1C1B1F),
//    onSurface = Color(0xFF1C1B1F),
//    */
//)

@Composable
fun HackatonTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
//    val colorScheme = when {
//        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
//            val context = LocalContext.current
//            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
//        }
//
//        darkTheme -> DarkColorScheme
//        else -> LightColorScheme
//    }

    MaterialTheme(
//        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}