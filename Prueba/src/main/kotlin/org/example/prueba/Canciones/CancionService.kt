package org.example.prueba.Canciones

import org.springframework.stereotype.Service

@Service
class CancionService(private val cancionRepository: CancionesRepositorio) {

    fun getAllCanciones(): List<Canciones.Cancion> = cancionRepository.findAll()

    fun saveCancion(cancion: Canciones.Cancion): Canciones.Cancion = cancionRepository.save(cancion)

    fun deleteCancion(id: String) = cancionRepository.deleteById(id)

    fun getCancionById(id: String): Canciones.Cancion? = cancionRepository.findById(id).orElse(null)

}