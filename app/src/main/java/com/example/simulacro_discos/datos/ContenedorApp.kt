package com.example.simulacro_discos.datos

import com.example.simulacro_discos.conexion.CancionServicioApi
import com.example.simulacro_discos.conexion.DiscoServicioApi
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface ContenedorApp{

    val discoRepositorio: DiscoRepositorio
    val cancionRepositorio: CancionRepositorio

}

class AppContenedor: ContenedorApp{

    private val baseUrl = "http://10.0.2.2:3000"

    private val json = Json { ignoreUnknownKeys = true }

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()


    //Disco
    private val servicioRetrofitDisco: DiscoServicioApi by lazy{
        retrofit.create(DiscoServicioApi::class.java)
    }

    override val discoRepositorio: DiscoRepositorio by lazy{
        ConexionDiscoRepositorio(servicioRetrofitDisco)
    }


    //Cancion
    private val servicioRetrofitCancion: CancionServicioApi by lazy{
        retrofit.create(CancionServicioApi::class.java)
    }

    override val cancionRepositorio: CancionRepositorio by lazy{
        ConexionCancionRepositorio(servicioRetrofitCancion)
    }
}