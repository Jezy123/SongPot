package org.example.prueba

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import javax.print.attribute.standard.RequestingUserName

@Document(collection = "Usuarios")
data class Usuario(
    @Id val id: String? = null,
    val username: String,
    val password: String,
    val likedSongs: MutableList<String> = mutableListOf(), // Cambiado a MutableList
    val dislikedSongs: MutableList<String> = mutableListOf() // Ahora puede ser null

)