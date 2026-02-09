package com.example.simulacro_discos

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.simulacro_discos.datos.DiscoRepositorio
import com.example.simulacro_discos.modelo.Disco
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException

sealed interface DiscoUIState{

    data class ObtenerLista(val discos: List<Disco>) : DiscoUIState
    data class CrearExito(val disco: Disco) : DiscoUIState
    data class ActualizarExito(val disco: Disco) : DiscoUIState
    data class EliminarExito(val id: String) : DiscoUIState

    object Error: DiscoUIState
    object Cargando: DiscoUIState
}


class DiscoViewModel(private val discoRepositorio: DiscoRepositorio): ViewModel(){
    var discoUIState: DiscoUIState by mutableStateOf(DiscoUIState.Cargando)

    var discoPulsado by mutableStateOf(Disco("", "", "", "", 0, 0.0, "", 0, emptyList()))
        private set



    init{
        obtenerDiscos()
    }

    fun obtenerDiscos(){
        viewModelScope.launch{
            discoUIState = DiscoUIState.Cargando
            discoUIState = try{
                val listaDiscos = discoRepositorio.obtenerDiscos()
                DiscoUIState.ObtenerLista(listaDiscos)
            } catch (e: IOException){
                DiscoUIState.Error

            } catch (e: HttpException){
                DiscoUIState.Error
            }
        }
    }


    fun insertarDisco(disco: Disco){
        viewModelScope.launch {
            discoUIState = DiscoUIState.Cargando
            discoUIState = try{
                val disco_nuevo = discoRepositorio.insertarDisco(disco)
                DiscoUIState.CrearExito(disco)
            } catch (e: IOException) {
                DiscoUIState.Error
            }
        }
    }


    fun actualizarDisco(id: String, disco: Disco){
        viewModelScope.launch{
            discoUIState = DiscoUIState.Cargando
            discoUIState = try{
               val disco_actualizar = discoRepositorio.editarDisco(id = id, disco = disco)
                DiscoUIState.ActualizarExito(disco_actualizar)
            }catch (e: IOException) {
                DiscoUIState.Error
            }
        }
    }


    fun actualizarDiscoPulsado(disco: Disco) {
        discoPulsado = disco
    }


    fun eliminarDisco(id: String) {
        viewModelScope.launch {
            discoUIState = DiscoUIState.Cargando
            discoUIState = try {
                discoRepositorio.eliminarDisco(id)
                DiscoUIState.EliminarExito(id)
            } catch (e: IOException) {
                DiscoUIState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val aplicacion = (this[APPLICATION_KEY] as androidapp)
                val DiscoRepositorio = aplicacion.contenedor.discoRepositorio
                DiscoViewModel(discoRepositorio = DiscoRepositorio)
            }
        }
    }
}
