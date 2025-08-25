package org.example.prueba.Canciones

import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/canciones")
class CancionController(private val cancionService: CancionService) {

    @GetMapping
    fun getAllCanciones(): List<Canciones.Cancion> = cancionService.getAllCanciones()

    @GetMapping("/random")
    fun getRandomCanciones(): List<Canciones.Cancion> =
        cancionService.getAllCanciones().shuffled().take(1)

    @GetMapping("/{id}")
    fun getCancionById(@PathVariable id: String): Canciones.Cancion? = cancionService.getCancionById(id)

    @PostMapping
    fun createCancion(@RequestBody cancion: Canciones.Cancion): Canciones.Cancion = cancionService.saveCancion(cancion)

    @PostMapping("/bulk")
    fun createCanciones(@RequestBody canciones: List<Canciones.Cancion>): List<Canciones.Cancion> =
        canciones.map { cancionService.saveCancion(it) }

}