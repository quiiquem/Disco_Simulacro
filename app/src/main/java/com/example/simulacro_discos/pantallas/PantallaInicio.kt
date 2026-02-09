package com.example.simulacro_discos.pantallas

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.simulacro_discos.DiscoUIState
import com.example.simulacro_discos.modelo.Disco

@Composable
fun PantallaInicio(
    modifier: Modifier,
    discoUIState: DiscoUIState,
    onDiscoPulsado: (Disco) -> Unit,
    onDiscoEliminado: (String) -> Unit,
    onInsertarClick: () -> Unit,
    onDiscosObtenidos: () -> Unit
) {
    Box(modifier = modifier) {
        when(discoUIState) {
            is DiscoUIState.Cargando -> PantallaCargando()
            is DiscoUIState.Error -> PantallaError()
            is DiscoUIState.ObtenerLista -> {
                ListaDiscos(
                    lista = discoUIState.discos,
                    onDiscoPulsado = onDiscoPulsado,
                    onDiscoEliminado = onDiscoEliminado
                )
            }
            is DiscoUIState.EliminarExito -> onDiscosObtenidos()
            //la unica forma que he logrado que funcione esto de memoria sin irme demasiado a la IA
            else -> {}
        }

        FloatingActionButton(
            onClick = { onInsertarClick() },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Insertar Disco"
            )
        }
    }
}

@Composable
fun PantallaCargando(modifier: Modifier = Modifier) {
Text("cargando")
}

@Composable
fun PantallaError(modifier: Modifier = Modifier) {
   Text("error")
}


@Composable
fun ListaDiscos(modifier: Modifier = Modifier,
                lista: List<Disco>,
                onDiscoPulsado: (Disco) ->Unit,
                onDiscoEliminado: (String) -> Unit) {

    LazyColumn {
        items(lista) { disco ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .combinedClickable(
                        onClick  = { onDiscoPulsado(disco) },
                        onLongClick = { onDiscoEliminado(disco.id) },
                    )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = disco.titulo)
                    Text(text = "${disco.anyo}")
                    Text(text = disco.genero)

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))


                    disco.tracks.forEach { cancion ->
                        Text(text = "${cancion.number}. ${cancion.nombre_cancion}")
                    }
                }
            }
        }
    }
}