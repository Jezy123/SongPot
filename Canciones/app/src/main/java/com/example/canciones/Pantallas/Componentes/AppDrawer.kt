package com.example.canciones.Pantallas.Componentes

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material3.ButtonDefaults
import coil.compose.AsyncImage

@Composable
fun AppDrawer(navController: NavController) {
    val context = LocalContext.current

    // Función para cerrar sesión
    fun logout(context: Context) {
        val sharedPreferences = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.remove("username") // Eliminar la clave "username"
        editor.apply()
    }

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(350.dp)
            .background(Color(0xFFFAFAFA)) // Fondo suave
            .padding(top = 30.dp) // Espacio superior
    ) {
        Spacer(modifier = Modifier.height(36.dp))
        // Menú Principal
        val imageUrl =
            "https://icons.veryicon.com/png/o/animal/pet-shop/alpaca.png" // Cambia esta URL por la de tu imagen

        AsyncImage(
            model = imageUrl,
            contentDescription = "Imagen de Encabezado",
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp) // Puedes ajustar el tamaño de la imagen
                .padding(bottom = 16.dp) // Espacio abajo de la imagen

        )
        Spacer(modifier = Modifier.height(36.dp))
        DrawerItem(
            icon = Icons.Default.Home,
            text = "Menú Principal",
            onClick = { navController.navigate("Portada") }
        )

        // Añadir Canción
        DrawerItem(
            icon = Icons.Default.Person,
            text = "Mis Canción",
            onClick = { navController.navigate("MisCanciones") }
        )

        DrawerItem(
            icon = Icons.Default.Settings,
            text = "Añadir Canción",
            onClick = { navController.navigate("AñadirCancion") }
        )

        // Descubrir Canción
        DrawerItem(
            icon = Icons.Default.Search,
            text = "Descubrir Canción",
            onClick = { navController.navigate("Descubrir") }
        )

        // Valorar Canción
        DrawerItem(
            icon = Icons.Default.ThumbUp,
            text = "Valorar",
            onClick = { navController.navigate("Valorar") }
        )

        Spacer(modifier = Modifier.weight(1f)) // Relleno flexible para empujar el botón de logout hacia abajo

        // Botón de Logout
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 20.dp), // Espacio inferior
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    logout(context)
                    navController.navigate("Login")
                },

                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,  // Color de fondo del botón
                    contentColor = Color.White   // Color del texto
                ),
            ) {
                Text(
                    text = "Cerrar Sesión",
                )
            }
        }
    }
}

// Composable para cada elemento del Drawer
@Composable
fun DrawerItem(icon: ImageVector, text: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = text,
            modifier = Modifier
                .size(38.dp)
                .padding(end = 16.dp), // Espacio entre el icono y el texto
            tint = Color(0xFF6200EE) // Color del icono
        )
        Text(
            text = text,
            color = Color(0xFF333333) // Color del texto
        )
    }
}
