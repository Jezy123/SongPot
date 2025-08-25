package com.example.canciones.InicioDeSesion

data class RegisterRequest(
    val username: String,
    val password: String,
    val likedSongs: List<String> = emptyList(),
    val dislikedSongs: List<String> = emptyList()
)
