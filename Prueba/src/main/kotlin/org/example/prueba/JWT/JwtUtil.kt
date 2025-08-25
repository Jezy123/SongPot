package org.example.prueba.JWT

import io.jsonwebtoken.Jwts
import org.springframework.stereotype.Component
import java.util.*

@Component
class JwtTokenUtil {

    private val secretKey = "your-secret-key" // Cambia esto por tu propia clave secreta

    fun isTokenValid(token: String): Boolean {
        // Validar el token aquí (expiración, firma, etc.)
        try {
            val claims = Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .body
            return !claims.expiration.before(Date()) // Verificar que el token no haya expirado
        } catch (e: Exception) {
            return false
        }
    }

    fun getUsernameFromToken(token: String): String {
        val claims = Jwts.parser()
            .setSigningKey(secretKey)
            .parseClaimsJws(token)
            .body
        return claims.subject // Obtiene el nombre de usuario desde el token
    }
}
