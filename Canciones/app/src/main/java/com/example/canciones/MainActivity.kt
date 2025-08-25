package com.example.canciones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.canciones.Pantallas.Login
import com.example.canciones.Pantallas.*
import com.example.canciones.ui.theme.CancionesTheme
import getUsername

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CancionesTheme {
                val navController = rememberNavController()
                val context = LocalContext.current
                val username = getUsername(context)

                // Determina la pantalla de inicio en función de la sesión del usuario
                val startDestination = if (username != null) "Portada" else "Login"

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(navController = navController, startDestination = startDestination) {
                        composable("Portada") { Portada(navController) }
                        composable("Login") { Login(navController) }
                        composable("Descubrir") { Descubrir(navController) }
                        composable("AñadirCancion") { AñadirCancionScreen(navController) }
                        composable("Registro") { Register(navController) }
                        composable("MisCanciones") { MisCanciones(navController) }
                        composable("Valorar") { Valorar(navController) }
                    }
                }
            }
        }
    }
}


