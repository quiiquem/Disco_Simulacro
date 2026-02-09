package com.example.simulacro_discos.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Cancion(
    @SerialName(value= "number")
    val number: Int = 0,
    @SerialName(value = "name")
    val nombre_cancion: String,
    @SerialName(value = "duration")
    val duracion_cancion: Double,
    @SerialName(value ="isExplicit")
    val explicito: Boolean
)
