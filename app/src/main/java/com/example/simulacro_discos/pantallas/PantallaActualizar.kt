package com.example.simulacro_discos.pantallas


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import com.example.simulacro_discos.modelo.Cancion
import com.example.simulacro_discos.modelo.Disco

@Composable
fun PantallaActualizar(modifier: Modifier, onActualizarDisco:(Disco) -> Unit ,
                       disco: Disco) {

    Column(){
Text("ACTUALIZAR DISCO")

        var nombre by remember { mutableStateOf(disco.titulo) }
        var artista by remember { mutableStateOf(disco.artista) }
        var anyo by remember { mutableStateOf(disco.anyo.toString()) }
        var genero by remember { mutableStateOf(disco.genero) }
        var duracion by remember { mutableStateOf(disco.duracion.toString()) }
        var precio by remember { mutableStateOf(disco.precio.toString()) }
        var url by remember { mutableStateOf(disco.url) }
        var lista = mutableListOf<Cancion>()

        TextField(
            value = disco.id,
            label =  { Text(text = "Id") },
            onValueChange = {},
            enabled = false
        )

        Text("nombre del disco")

        TextField(
            value = nombre,
            label = {Text(text = disco.titulo)},
            isError = nombre.isBlank(),
            onValueChange = {nombre = it},
        )

        Text("artista del disco")

        TextField(
            value = artista,
            label = {Text(text = "artista del disco")},
            isError = artista.isBlank(),
            onValueChange = {artista = it},
        )


        Text("precio del disco")

        TextField(
            value = precio,
            label = {Text(text = "precio del disco")},
            isError = precio.isBlank(),
            onValueChange = {value -> precio = value.filter {it.isDigit() || it == '.'}},
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Decimal)
        )

        Text("año del disco")

        TextField(
            value = anyo,
            label = {Text(text = "año del disco")},
            isError = anyo.isBlank(),
            onValueChange = {value -> anyo = value.filter {it.isDigit()}},
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number)
        )

        Text("duracion del disco")
        TextField(
            value = duracion,
            label = {Text(text = "año del disco")},
            isError = duracion.isBlank(),
            onValueChange = {value -> duracion = value.filter {it.isDigit()}},
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number)
        )

        Text("genero del disco")
        TextField(
            value = genero,
            label = {Text(text = "genero del disco")},
            isError = genero.isBlank(),
            onValueChange = {genero = it},
        )

        Button(onClick = {val discoActualizado = Disco(id = disco.id, titulo = nombre, artista = artista,
            anyo = anyo.toInt(), genero = genero, duracion = duracion.toInt(), precio = precio.toDouble(),
            url = url, tracks = lista)
            onActualizarDisco(discoActualizado)}, enabled = nombre.isNotBlank() && artista.isNotBlank()
                && anyo.isNotBlank() && genero.isNotBlank() && duracion.isNotBlank() && precio.isNotBlank()
                && url.isNotBlank()){
                Text("ACTUALIZAR")
        }
    }
}