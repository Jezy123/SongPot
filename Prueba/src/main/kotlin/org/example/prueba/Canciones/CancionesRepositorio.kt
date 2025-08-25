package org.example.prueba.Canciones

import org.springframework.stereotype.Repository
import org.springframework.data.mongodb.repository.MongoRepository

interface CancionesRepositorio : MongoRepository<Canciones.Cancion, String> {

}

