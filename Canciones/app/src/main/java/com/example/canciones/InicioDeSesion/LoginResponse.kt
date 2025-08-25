package com.example.canciones.InicioDeSesion

data class LoginResponse(
    val message: String,     // Mensaje de la respuesta, como "Login exitoso"     // El token JWT que el backend retorna
    val usuario: Usuario    // La información del usuario, como username y likedSongs
)



data class Usuario(
    val username: String,       // Nombre de usuario
    val likedSongs: List<String>,
    val dislikedSongs: List<String>
)