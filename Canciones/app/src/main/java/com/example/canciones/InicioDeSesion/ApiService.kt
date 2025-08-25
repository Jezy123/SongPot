package com.example.canciones.InicioDeSesion

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @POST("usuarios/login")
    suspend fun login(@Body loginRequest: LoginRequest): LoginResponse

    @POST("usuarios")
    suspend fun createUsers(@Body registerRequest: RegisterRequest):  Response<Void>

    @POST("canciones")
    suspend fun agregarCancion(@Body cancion: Cancion): Response<Void>

    @GET("canciones/random")
    suspend fun getRandomCanciones(): List<Cancion>

    @GET("canciones/{id}")
    suspend fun buscarCancionId(@Path("id") id: String,): Cancion

    @PATCH("usuarios/{username}/like")
    suspend fun agregarLike(
        @Path("username") username: String,
        @Body songId: String
    ): Response<Usuario>

    @PATCH("usuarios/{username}/dislike")
    suspend fun agregarDislike(
        @Path("username") username: String,
        @Body songId: String
    ): Response<Usuario>

    @GET("usuarios/{username}/liked")
    suspend fun obtenerCancionesQueLeGustan(
        @Path("username") username: String
    ): Response<List<String>> // Retorna los IDs de las canciones que le gustan

    @GET("usuarios/{username}/disliked")
    suspend fun obtenerCancionesQueNoLeGustan(
        @Path("username") username: String
    ): Response<List<String>> // Retorna los IDs de las canciones que le gustan

}
