package com.example.canciones.CRUD

import com.example.canciones.InicioDeSesion.Cancion
import com.example.canciones.InicioDeSesion.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun subirCancion(cancion: Cancion, onResult: (Boolean) -> Unit) {
    try {
        val response = withContext(Dispatchers.IO) {
            RetrofitClient.apiService.agregarCancion(cancion)
        }

        if (response.isSuccessful) {
            onResult(true) // La canción se subió correctamente
        } else {
            onResult(false) // Hubo un error en la petición
        }
    } catch (e: Exception) {
        onResult(false) // Fallo en la conexión o error inesperado
    }
}



