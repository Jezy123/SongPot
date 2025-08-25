package org.example.prueba.Canciones

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

class Canciones {
    @Document(collection = "Canciones")
    data class Cancion(
        @Id val id: String? = null,
        val titulo: String,
        val artista: String,
        val genero: String,
        val urlAudio: String
    )

}