package org.example.prueba

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories

@SpringBootApplication
@EnableMongoRepositories("org.example.prueba")
class PruebaApplication

fun main(args: Array<String>) {
    runApplication<PruebaApplication>(*args)
}
