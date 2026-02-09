package com.example.simulacro_discos

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.simulacro_discos.modelo.Disco
import com.example.simulacro_discos.modelo.Rutas
import com.example.simulacro_discos.pantallas.PantallaActualizar
import com.example.simulacro_discos.pantallas.PantallaInicio
import com.example.simulacro_discos.pantallas.PantallaInsertar


enum class Pantallas(@StringRes val titulo: Int) {
    Inicio(titulo = R.string.pantalla_inicio),
    Insertar(titulo = R.string.pantalla_insertar),
    Listar(titulo = R.string.pantalla_listar),

    Actualizar(titulo = R.string.pantalla_actualizar)
}


val listaRutas = listOf(
    Rutas(Pantallas.Inicio.titulo, Pantallas.Inicio.name, Icons.Filled.Home, Icons.Outlined.Home),
    Rutas(Pantallas.Listar.titulo, Pantallas.Listar.name,  Icons.Filled.List, Icons.Outlined.List),
    Rutas(Pantallas.Actualizar.titulo, Pantallas.Actualizar.name, Icons.Filled.Edit, Icons.Outlined.Edit),
    Rutas(Pantallas.Insertar.titulo, Pantallas.Insertar.name, Icons.Filled.Add, Icons.Outlined.Add)
)


@Composable
fun NavegacionBar(
    viewModel_D: DiscoViewModel = viewModel(factory = DiscoViewModel.Factory),
    navController: NavHostController = rememberNavController()
){
    var selectedItem by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                listaRutas.forEachIndexed { indice, ruta ->
                    NavigationBarItem(
                        icon = {
                            if(selectedItem == indice)
                                Icon(
                                    imageVector = ruta.iconoLleno,
                                    contentDescription = stringResource(id = ruta.nombre)
                                )
                            else
                                Icon(
                                    imageVector = ruta.iconoVacio,
                                    contentDescription = stringResource(id = ruta.nombre)
                                )
                        },
                        label = { Text(stringResource(id = ruta.nombre)) },
                        selected = selectedItem == indice,
                        onClick = {
                            selectedItem = indice
                            navController.navigate(ruta.ruta)
                        }
                    )
                }
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Pantallas.Inicio.name,
            modifier = Modifier.padding(innerPadding)
        ) {


            composable(route = Pantallas.Inicio.name) {
                PantallaInicio(
                    modifier = Modifier.fillMaxSize(),
                    discoUIState = viewModel_D.discoUIState,
                    onDiscoPulsado = { disco ->
                        viewModel_D.actualizarDiscoPulsado(disco)
                        navController.navigate(Pantallas.Actualizar.name)
                    },
                    onDiscoEliminado = { id ->
                        viewModel_D.eliminarDisco(id)
                    },
                    onInsertarClick = {
                        navController.navigate(Pantallas.Insertar.name)
                    },
                    onDiscosObtenidos = {
                        viewModel_D.obtenerDiscos()
                    }
                )
            }
            composable(route = Pantallas.Insertar.name) {
                PantallaInsertar(
                    modifier = Modifier
                        .fillMaxSize(),
                   onInsertarDisco = {
                       viewModel_D.insertarDisco(it)
                       navController.popBackStack(Pantallas.Inicio.name, inclusive =  false)
                       viewModel_D.obtenerDiscos()
                   })
            }
            composable(route = Pantallas.Actualizar.name) {
                PantallaActualizar(
                    modifier = Modifier.fillMaxSize(),
                    disco = viewModel_D.discoPulsado,
                    onActualizarDisco = { discoActualizado ->
                        viewModel_D.actualizarDisco(id = discoActualizado.id, disco = discoActualizado)
                        navController.popBackStack(Pantallas.Inicio.name, inclusive =  false)
                        viewModel_D.obtenerDiscos()
                    }
                )
            }
        }
    }
}