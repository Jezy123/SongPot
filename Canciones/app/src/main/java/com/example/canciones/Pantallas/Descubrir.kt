package com.example.canciones.Pantallas

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.example.canciones.InicioDeSesion.Cancion
import com.example.canciones.InicioDeSesion.RetrofitClient
import com.example.canciones.Pantallas.Componentes.AppDrawer
import com.example.canciones.Pantallas.Componentes.TopBar
import getUsername
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Descubrir(navController: NavController) {
    val context = LocalContext.current
    val username = getUsername(context) // Recuperamos el username desde SharedPreferences
    val canciones = remember { mutableStateOf<List<Cancion>>(emptyList()) }
    val likedSongs = remember { mutableSetOf<String>() }
    val dislikedSongs = remember { mutableSetOf<String>() }
    val isLoading = remember { mutableStateOf(false) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    suspend fun obtenerCancionesRandom(intentos: Int = 0) {
        try {
            val response = withContext(Dispatchers.IO) {
                RetrofitClient.apiService.getRandomCanciones()
            }

            // Filtramos las canciones que no están en las listas de "gustadas" o "no gustadas"
            canciones.value = response.filter { song ->
                val songId =
                    song.id?.toString() ?: "" // Asegúrate de que el id esté en formato String
                val songIdClean = songId.replace("\"", "") // Limpia los posibles comillas

                // Reemplaza `songIdClean.toString()` con solo `songIdClean`
                val isLiked = likedSongs.contains(songIdClean)
                val isDisliked = dislikedSongs.contains(songIdClean)

                Log.e("Descubrir", "LE gusta: ${likedSongs}")
                Log.e("Descubrir", "LE gusta: ${songIdClean}")

                !(isLiked || isDisliked)
            }

            // Si la lista de canciones está vacía y hemos intentado menos de 3 veces, intentamos nuevamente
            if (canciones.value.isEmpty() && intentos < 5) {
                obtenerCancionesRandom(intentos + 1) // Intentar nuevamente
            }

        } catch (e: Exception) {
            Log.e("Descubrir", "Error al obtener canciones: ${e.message}")
        }
    }


    suspend fun obtenerPreferenciasUsuario() {
        try {
            val responseLikes = username?.let {
                RetrofitClient.apiService.obtenerCancionesQueLeGustan(it)
            }
            likedSongs.clear()
            responseLikes?.body()?.let { likedSongs.addAll(it) }

            val responseDisLikes = username?.let {
                RetrofitClient.apiService.obtenerCancionesQueNoLeGustan(it)
            }
            responseDisLikes?.body()?.let { dislikedSongs.addAll(it) }
        } catch (e: Exception) {
            Log.e("Descubrir", "Error al obtener preferencias del usuario: ${e.message}")
        }
    }

    LaunchedEffect(true) {
        if (!isLoading.value) {
            isLoading.value = true
            obtenerPreferenciasUsuario()
            obtenerCancionesRandom()
            isLoading.value = false
        }
    }
    LaunchedEffect(isLoading.value) {
        obtenerCancionesRandom()
        isLoading.value = false
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = { AppDrawer(navController) }
    ) {
        Scaffold(
            topBar = {
                TopBar(
                    title = "Descubrir Canciones",
                    onMenuClick = { scope.launch { drawerState.open() } }
                )
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 120.dp)

            ) {
                if (canciones.value.isEmpty()) {
                    Text(text = "No hay más canciones disponibles.", fontSize = 16.sp)
                } else {
                    LazyColumn {
                        items(canciones.value) { cancion ->
                            var isVisible by remember { mutableStateOf(false) }
                            LaunchedEffect(Unit) { isVisible = true }

                            AnimatedVisibility(
                                visible = isVisible,
                                enter = fadeIn(animationSpec = tween(800)) + slideInVertically(
                                    initialOffsetY = { it / 2 }
                                ),
                                exit = fadeOut(animationSpec = tween(800)) + slideOutVertically(
                                    targetOffsetY = { it / 2 }
                                )
                            ) {
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                ) {
                                    Column(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = cancion.titulo,
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = cancion.artista,
                                            fontSize = 16.sp,
                                            color = Color.Gray
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        CancionView(cancion)

                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(16.dp),  // Ajusta el padding según tus necesidades
                                            horizontalArrangement = Arrangement.spacedBy(16.dp),  // Espacio entre los botones
                                            verticalAlignment = Alignment.CenterVertically  // Centra los íconos verticalmente
                                        ) {
                                            // Botón de Like
                                            Button(
                                                onClick = {
                                                    CoroutineScope(Dispatchers.Main).launch {
                                                        if (username != null) {
                                                            darLike(
                                                                cancion,
                                                                likedSongs,
                                                                dislikedSongs,
                                                                canciones,
                                                                username
                                                            )
                                                            obtenerCancionesRandom()
                                                        }
                                                    }
                                                },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = Color.Red,  // Color de fondo
                                                    contentColor = Color.White   // Color del texto y los íconos
                                                ),
                                                shape = MaterialTheme.shapes.medium,  // Forma redondeada del botón
                                                modifier = Modifier.height(48.dp)  // Altura del botón
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Favorite,
                                                    contentDescription = "Like",
                                                    tint = Color.White  // Aseguramos que el icono sea blanco
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))  // Espacio entre el ícono y el texto
                                                Text(
                                                    text = "Agregar",
                                                    color = Color.White
                                                ) // Texto blanco dentro del botón
                                            }

                                            // Botón de Dislike
                                            Button(
                                                onClick = {
                                                    CoroutineScope(Dispatchers.Main).launch {
                                                        if (username != null) {
                                                            darDislike(
                                                                cancion,
                                                                likedSongs,
                                                                dislikedSongs,
                                                                canciones,
                                                                username
                                                            )
                                                            obtenerCancionesRandom()

                                                        }
                                                    }
                                                },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = Color.Gray,  // Color de fondo
                                                    contentColor = Color.White   // Color del texto y los íconos
                                                ),
                                                shape = MaterialTheme.shapes.medium,  // Forma redondeada del botón
                                                modifier = Modifier.height(48.dp)  // Altura del botón
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Close,
                                                    contentDescription = "Dislike",
                                                    tint = Color.White  // Aseguramos que el icono sea blanco
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))  // Espacio entre el ícono y el texto
                                                Text(
                                                    text = "Quitar",
                                                    color = Color.White
                                                ) // Texto blanco dentro del botón
                                            }
                                        }

                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun CancionView(cancion: Cancion) {
    val context = LocalContext.current
    val webView = remember { WebView(context) }

    // Configura WebView
    webView.apply {
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.cacheMode = WebSettings.LOAD_NO_CACHE  // Controlar el caché con cacheMode
        webViewClient = WebViewClient()
        loadUrl(cancion.urlAudio)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
    ) {
        AndroidView(
            factory = { webView },
            modifier = Modifier
                .fillMaxWidth()
                .height(450.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
    }
}

suspend fun darLike(
    cancion: Cancion,
    likedSongs: MutableSet<String>,
    dislikedSongs: MutableSet<String>,
    cancionesState: MutableState<List<Cancion>>,
    username: String
) {
    cancion.id?.let { likedSongs.add(it) }
    RetrofitClient.apiService.agregarLike(username, cancion.id ?: "")
}

suspend fun darDislike(
    cancion: Cancion,
    likedSongs: MutableSet<String>,
    dislikedSongs: MutableSet<String>,
    cancionesState: MutableState<List<Cancion>>,
    username: String
) {
    cancion.id?.let { dislikedSongs.add(it) }
    RetrofitClient.apiService.agregarDislike(username, cancion.id ?: "")
}

