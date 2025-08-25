package org.example.prueba

import org.springframework.stereotype.Service

@Service
class UsuarioService(private val usuarioRepository: UsuariosRepositorio) {

    fun getAllUsuarios(): List<Usuario> = usuarioRepository.findAll()

    fun saveUsuario(usuario: Usuario): Usuario = usuarioRepository.save(usuario)

    fun getUsuariosConLikeEn(songId: String): List<Usuario> =
        usuarioRepository.findByLikedSongsContaining(songId)

    fun findByUsername(username: String): Usuario? =
        usuarioRepository.findByUsername(username)

    fun agregarLike(usuario: Usuario, songId: String): Usuario {

        if (!usuario.likedSongs?.contains(songId)!!) {
            usuario.likedSongs.add(songId)  // Agregar el ID de la canción a la lista de likes
        }
        return usuarioRepository.save(usuario) // Guardar los cambios en MongoDB
    }

    fun agregarDislike(usuario: Usuario, songId: String): Usuario {

        if (!usuario.dislikedSongs?.contains(songId)!!) {
            usuario.dislikedSongs.add(songId)
        }
        return usuarioRepository.save(usuario)
    }

    fun getLikedSongsByUsername(username: String): List<String> {
        // Buscar al usuario en la base de datos por su nombre de usuario
        val usuario = usuarioRepository.findByUsername(username)

        // Retornar la lista de ID de canciones que le gustan al usuario
        return usuario?.likedSongs ?: emptyList()
    }

    // Obtener las canciones que le disgustan a un usuario
    fun getDislikedSongsByUsername(username: String): List<String> {
        // Buscar al usuario en la base de datos por su nombre de usuario
        val usuario = usuarioRepository.findByUsername(username)

        // Retornar la lista de ID de canciones que le disgustan al usuario
        return usuario?.dislikedSongs ?: emptyList()
    }



}