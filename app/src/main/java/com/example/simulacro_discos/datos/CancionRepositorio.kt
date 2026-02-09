package com.example.simulacro_discos.datos

import com.example.simulacro_discos.conexion.CancionServicioApi
import com.example.simulacro_discos.modelo.Cancion


interface CancionRepositorio {

    suspend fun obtenerCanciones(): List<Cancion>

    suspend fun insertarCanciones(cancion: Cancion): Cancion

    suspend fun editarCancion(id: String, cancion: Cancion): Cancion

    suspend fun eliminarCancion(id: String): Cancion
}

    class ConexionCancionRepositorio
        (private val cancionServicioApi: CancionServicioApi) : CancionRepositorio {

        override suspend fun obtenerCanciones(): List<Cancion> =
            cancionServicioApi.obtenerCanciones()

        override suspend fun insertarCanciones(cancion: Cancion): Cancion =
            cancionServicioApi.insertarCancion(cancion)

        override suspend fun editarCancion(id: String, cancion: Cancion): Cancion =
            cancionServicioApi.actualizarCancion(id, cancion)

        override suspend fun eliminarCancion(id: String): Cancion =
            cancionServicioApi.eliminarCancion(id)


    }
