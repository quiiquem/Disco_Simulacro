package com.example.simulacro_discos

import android.app.Application
import com.example.simulacro_discos.datos.AppContenedor
import com.example.simulacro_discos.datos.ContenedorApp


class androidapp : Application() {
    lateinit var contenedor: ContenedorApp
    override fun onCreate() {
        super.onCreate()
        contenedor = AppContenedor()
    }
}