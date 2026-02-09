package com.example.simulacro_discos.datos

import com.example.simulacro_discos.conexion.DiscoServicioApi
import com.example.simulacro_discos.modelo.Cancion
import com.example.simulacro_discos.modelo.Disco

interface DiscoRepositorio{

    suspend fun obtenerDiscos(): List<Disco>

    suspend fun insertarDisco(disco: Disco): Disco

    suspend fun editarDisco(id: String, disco: Disco): Disco

    suspend fun eliminarDisco(id: String): Disco

    }

class ConexionDiscoRepositorio(

    private val discoServicioApi: DiscoServicioApi): DiscoRepositorio{

    override suspend fun obtenerDiscos(): List<Disco> = discoServicioApi.obtenerDiscos()

    override suspend fun insertarDisco(disco: Disco): Disco = discoServicioApi.insertarDisco(disco)

    override suspend fun editarDisco(id: String, disco: Disco): Disco = discoServicioApi.actualizarDisco(id, disco)

    override suspend fun eliminarDisco(id: String): Disco = discoServicioApi.eliminarDisco(id)


}