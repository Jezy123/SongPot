package com.example.canciones.Pantallas

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.canciones.InicioDeSesion.Cancion
import com.example.canciones.InicioDeSesion.RetrofitClient
import com.example.canciones.Pantallas.Componentes.AppDrawer
import com.example.canciones.Pantallas.Componentes.TopBar
import getUsername
import kotlinx.coroutines.launch

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MisCanciones(navController: NavController) {
    val context = LocalContext.current
    val username = getUsername(context) // Recuperamos el username desde SharedPreferences
    val canciones = remember { mutableListOf<Cancion>() }
    val likedSongs = remember { mutableListOf<String>() }
    val cancionesCargadas = remember { mutableSetOf<String>() } // Para evitar duplicados
    val isLoading = remember { mutableStateOf(false) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var indexActual = 0
    var maxLimit = 0

    suspend fun buscarCancion(id: String) {
        try {
            val idLimpio = id.replace("\"", "")
            val responseLikes = RetrofitClient.apiService.buscarCancionId(idLimpio)
            Log.e("Descubrir", "Error al obtener la canción: ${responseLikes.toString()}")
            canciones.add(responseLikes)
        } catch (e: Exception) {
            Log.e("Descubrir", "Error al obtener la canción: ${e.message}")
        }
    }

    suspend fun cargarLote() {
        val limit = 5

        if (likedSongs.isEmpty()) {
            Log.e("Descubrir", "No hay canciones para cargar.")
            return
        }

        // Obtenemos solo las canciones aún no procesadas
        val cancionesRestantes = likedSongs.drop(indexActual).filterNot { cancionesCargadas.contains(it) }

        if (cancionesRestantes.isEmpty()) {
            Log.e("Descubrir", "No hay más canciones para cargar.")
            return
        }

        // Tomamos el siguiente lote de canciones
        val cancionesParaCargar = cancionesRestantes.take(limit)

        cancionesParaCargar.forEach { cancion ->
            buscarCancion(cancion)
            cancionesCargadas.add(cancion)  // Marcar la canción como cargada
        }

        // Avanzamos el índice sumando la cantidad de canciones cargadas
        indexActual += cancionesParaCargar.size

        Log.d("Descubrir", "Cargadas ${cancionesParaCargar.size} canciones. Nuevo índice: $indexActual")
    }

    suspend fun obtenerPreferenciasUsuario() {
        try {
            val responseLikes = username?.let {
                RetrofitClient.apiService.obtenerCancionesQueLeGustan(it)
            }
            responseLikes?.body()?.let {
                likedSongs.addAll(it)
            }
            maxLimit = likedSongs.size
            cargarLote()
        } catch (e: Exception) {
            Log.e("Descubrir", "Error al obtener preferencias del usuario: ${e.message}")
        }
    }

    // Cargar las canciones cuando se inicializa la pantalla
    LaunchedEffect(true) {
        if (!isLoading.value) {
            isLoading.value = true
            obtenerPreferenciasUsuario()
            // Cargar las primeras canciones
            isLoading.value = false
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = { AppDrawer(navController) }
    ) {
        Scaffold(
            topBar = {
                TopBar(
                    title = "Mis Canciones",
                    onMenuClick = { scope.launch { drawerState.open() } }
                )
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 120.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (canciones.isEmpty()) {
                    Text(text = "No hay más canciones agregadas.", fontSize = 16.sp)
                } else {
                    LazyColumn {
                        items(canciones) { cancion ->
                            CancionCard(cancion) // Mostrar una tarjeta con la información de la canción
                        }
                    }

                    // Botón para cargar más canciones
                    if (isLoading.value) {
                        CircularProgressIndicator(modifier = Modifier.padding(16.dp))
                    } else {
                        Button(
                            onClick = {
                                // Cargar más canciones
                                scope.launch {
                                    isLoading.value = true
                                    cargarLote() // Cargar más canciones
                                    isLoading.value = false
                                }
                            },
                            modifier = Modifier.padding(top = 16.dp)
                        ) {
                            Text("Cargar más canciones")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CancionCard(cancion: Cancion) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            Text(text = "Título: ${cancion.titulo}")
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Artista: ${cancion.artista}")
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Género: ${cancion.genero}")
            Spacer(modifier = Modifier.height(8.dp))

            // Hacer el audioUrl clickeable
            val annotatedString = buildAnnotatedString {
                append("Escuchar Audio")
                addStringAnnotation(
                    tag = "URL",
                    annotation = cancion.urlAudio,
                    start = 0,
                    end = 14
                )
            }

            ClickableText(
                text = annotatedString,
                onClick = { offset ->

                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(cancion.urlAudio))
                        context.startActivity(intent)

                },
                style = androidx.compose.ui.text.TextStyle(color = Color.Blue)
            )
        }
    }
}
