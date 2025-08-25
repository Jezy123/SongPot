package com.example.canciones.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)


// Define el esquema de colores claro (Light color scheme)
private val LightColorScheme = lightColorScheme(
    primary = Primarios,           // Color para los elementos primarios
    secondary = Secundarios,       // Color para los elementos secundarios
    background = Fondo,            // Fondo de la pantalla
    surface = Color.White,         // Fondo de los elementos (como tarjetas o botones)
    onPrimary = Color.Black,       // Color del texto sobre el color primario
    onSecondary = Color.Black,     // Color del texto sobre el color secundario
    onBackground = Color.White,    // Color del texto sobre el fondo
    onSurface = Color.Black        // Color del texto sobre los elementos
)


@Composable
fun CancionesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}