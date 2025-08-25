package org.example.prueba.JWT


import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.example.prueba.Usuario
import java.util.Date

// Método para generar el token JWT
fun generarToken(usuario: Usuario): String {
    val key = Keys.secretKeyFor(io.jsonwebtoken.SignatureAlgorithm.HS256) // Puedes guardar la clave secreta de forma más segura
    return Jwts.builder()
        .setSubject(usuario.username)
        .setExpiration(Date(System.currentTimeMillis() + 3600000)) // El token expira en 1 hora
        .signWith(key)
        .compact()
}
