package org.example.prueba

import org.example.prueba.JWT.generarToken
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/usuarios")
class UsuarioController(private val usuarioService: UsuarioService) {

    @GetMapping
    fun getAllUsuarios(): List<Usuario> = usuarioService.getAllUsuarios()

    @PostMapping
    fun createUsuario(@RequestBody usuario: Usuario): ResponseEntity<Usuario> {
        println("Recibiendo solicitud para crear usuario: $usuario")  // Agrega un log
        val savedUsuario = usuarioService.saveUsuario(usuario)
        return if (savedUsuario != null) {
            ResponseEntity.ok(savedUsuario)
        } else {
            ResponseEntity.badRequest().body(null)
        }
    }

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): ResponseEntity<Any> {
        val usuario = usuarioService.findByUsername(request.username)

        return if (usuario != null && usuario.password == request.password) {

            // Retornar solo los datos que quieres compartir, sin la contraseña
            val loginResponse = mapOf(
                "message" to "Login exitoso",
                "usuario" to mapOf("id" to usuario.id, "username" to usuario.username), // Solo devolver info relevante

            )

            ResponseEntity.ok(loginResponse)
        } else {
            ResponseEntity.status(401).body(mapOf("message" to "Credenciales inválidas"))
        }
    }

    @PatchMapping("/{username}/like")
    fun agregarLike(@PathVariable username: String, @RequestBody songId: String): ResponseEntity<Any> {
        val usuario = usuarioService.findByUsername(username)
        return if (usuario != null) {
            val updatedUsuario = usuarioService.agregarLike(usuario, songId)
            ResponseEntity.ok(updatedUsuario)
        } else {
            ResponseEntity.status(404).body(mapOf("message" to "Usuario no encontrado"))
        }
    }

    @PatchMapping("/{username}/dislike")
    fun agregarDislike(@PathVariable username: String, @RequestBody songId: String): ResponseEntity<Any> {
        val usuario = usuarioService.findByUsername(username)
        return if (usuario != null) {
            val updatedUsuario = usuarioService.agregarDislike(usuario, songId)
            ResponseEntity.ok(updatedUsuario)
        } else {
            ResponseEntity.status(404).body(mapOf("message" to "Usuario no encontrado"))
        }
    }
    @GetMapping("/{username}/liked")
    fun getLikedSongs(@PathVariable username: String): List<String> {
        // Aquí devuelves las canciones que el usuario ha "likeado"
        return usuarioService.getLikedSongsByUsername(username)
    }

    @GetMapping("/{username}/disliked")
    fun getDislikedSongs(@PathVariable username: String): List<String> {
        // Aquí devuelves las canciones que el usuario ha "dislikeado"
        return usuarioService.getDislikedSongsByUsername(username)
    }

}

data class LoginRequest(val username: String, val password: String)