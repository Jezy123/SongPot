package com.example.canciones.Pantallas

import android.annotation.SuppressLint
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.*
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController
import com.example.canciones.CRUD.subirCancion
import com.example.canciones.InicioDeSesion.Cancion
import com.example.canciones.Pantallas.Componentes.AppDrawer
import com.example.canciones.Pantallas.Componentes.BotonBar
import com.example.canciones.Pantallas.Componentes.TopBar
import getUsername
import kotlinx.coroutines.launch

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AñadirCancionScreen(navController: NavHostController) {
    var titulo by remember { mutableStateOf("") }
    var artista by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var urlAudio by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var username = getUsername(context)
    val scrollState = rememberScrollState()
    val testState = remember { mutableStateOf(false) }
    // Validación de los campos
    val isFormValid =
        titulo.isNotEmpty() && artista.isNotEmpty() && genero.isNotEmpty() && urlAudio.isNotEmpty()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = { AppDrawer(navController) }) {

        Scaffold(
            topBar = {
                if (username != null) {
                    TopBar(
                        title = username,
                        onMenuClick = {
                            scope.launch { drawerState.open() }
                        }
                    )
                }
            },
            bottomBar = {
                BotonBar(testState)
            }
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(6.dp, top = 130.dp)
                    .verticalScroll(scrollState),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Añadir Canción", fontSize = 24.sp, fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    textStyle = TextStyle(
                        color = Color.White, // Cambia aquí el color del texto
                        fontSize = 16.sp // Puedes también cambiar el tamaño del texto si lo deseas
                    ),
                    label = { Text("Título") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = artista,
                    onValueChange = { artista = it },
                    textStyle = TextStyle(
                        color = Color.White, // Cambia aquí el color del texto
                        fontSize = 16.sp // Puedes también cambiar el tamaño del texto si lo deseas
                    ),
                    label = { Text("Artista") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = genero,
                    onValueChange = { genero = it },
                    textStyle = TextStyle(
                        color = Color.White, // Cambia aquí el color del texto
                        fontSize = 16.sp // Puedes también cambiar el tamaño del texto si lo deseas
                    ),
                    label = { Text("Género") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = urlAudio,
                    onValueChange = { urlAudio = it },
                    textStyle = TextStyle(
                        color = Color.White, // Cambia aquí el color del texto
                        fontSize = 16.sp // Puedes también cambiar el tamaño del texto si lo deseas
                    ),
                    label = { Text("URL de Audio (Spotify,Youtube)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Cyan,  // Color de fondo del botón
                        contentColor = Color.Black   // Color del texto
                    ),
                    onClick = {
                        if (isFormValid) {
                            val nuevaCancion = Cancion(
                                titulo = titulo,
                                artista = artista,
                                genero = genero,
                                urlAudio = urlAudio
                            )

                            // Subir la canción en una corrutina
                            scope.launch {
                                subirCancion(nuevaCancion) { exito ->
                                    mensaje =
                                        if (exito) "Canción añadida con éxito 🎵" else "Error al añadir la canción 😢"
                                }
                            }
                        } else {
                            mensaje = "Por favor, completa todos los campos."
                        }
                    },

                    modifier = Modifier.fillMaxWidth()

                ) {
                    Text("Añadir Canción")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = mensaje,
                    color = if (mensaje.contains("éxito")) Color.Green else Color.Red
                )

                if (testState.value) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(5.dp)
                    ) {
                        AndroidView(
                            factory = { context ->
                                WebView(context).apply {
                                    settings.javaScriptEnabled = true
                                    settings.domStorageEnabled = true
                                    webViewClient = WebViewClient()
                                    loadUrl(urlAudio)
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(450.dp)
                        )
                    }
                }
            }
        }
    }
}