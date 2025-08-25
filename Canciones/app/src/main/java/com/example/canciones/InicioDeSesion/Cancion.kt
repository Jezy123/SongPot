package com.example.canciones.InicioDeSesion

data class Cancion(
    val id: String? = null, // Identificador único para la canción
    val titulo: String = "",  // Título de la canción
    val artista: String = "", // Artista de la canción
    val genero: String = "",  // Género de la canción
    val urlAudio: String = "" // URL del archivo de audio de la canción
)
