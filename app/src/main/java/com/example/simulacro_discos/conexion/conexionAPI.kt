package com.example.simulacro_discos.conexion

import com.example.simulacro_discos.modelo.Cancion
import com.example.simulacro_discos.modelo.Disco
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path


interface DiscoServicioApi{

    @GET("albums")
    suspend fun obtenerDiscos(): List<Disco>
    @POST("albums")
    suspend fun insertarDisco(
        @Body disco: Disco
    ): Disco

    @PUT("albums/{id}")
    suspend fun actualizarDisco(
        @Path("id") id: String,
        @Body disco: Disco
    ): Disco

    @DELETE("albums/{id}")
    suspend fun eliminarDisco(
        @Path("id") id: String
    ): Disco
}




interface CancionServicioApi{

    @GET("tracks")
    suspend fun obtenerCanciones(): List<Cancion>
    @POST("tracks")
    suspend fun insertarCancion(
        @Body cancion: Cancion
    ): Cancion

    @PUT("tracks/{id}")
    suspend fun actualizarCancion(
        @Path("id") id: String,
        @Body cancion: Cancion
    ): Cancion

    @DELETE("tracks/{id}")
    suspend fun eliminarCancion(
        @Path("id") id: String
    ): Cancion
}

