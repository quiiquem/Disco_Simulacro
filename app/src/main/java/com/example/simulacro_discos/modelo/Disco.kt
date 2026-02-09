package com.example.simulacro_discos.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Disco(
    @SerialName(value="id")
    val id: String = "",
    @SerialName(value="title")
    val titulo: String,
    @SerialName(value="artist")
    val artista: String,
    @SerialName(value = "genre")
    val genero: String,
    @SerialName(value ="year")
    val anyo: Int,
    @SerialName(value="price")
    val precio: Double,
    @SerialName(value="coverUrl")
    val url: String,
    @SerialName(value = "duration")
    val duracion: Int,
    @SerialName(value ="tracks")
    val tracks: List<Cancion>
)
