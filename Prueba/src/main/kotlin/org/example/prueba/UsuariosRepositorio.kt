package org.example.prueba

import org.springframework.data.mongodb.repository.MongoRepository

interface UsuariosRepositorio : MongoRepository<Usuario, String> {
    fun findByLikedSongsContaining(songId: String): List<Usuario>
    fun findByUsername(username: String): Usuario?
}