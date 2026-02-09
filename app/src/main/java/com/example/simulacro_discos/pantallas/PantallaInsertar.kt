package com.example.simulacro_discos.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.simulacro_discos.DiscoUIState
import com.example.simulacro_discos.modelo.Cancion
import com.example.simulacro_discos.modelo.Disco


@Composable
fun PantallaInsertar(modifier: Modifier, onInsertarDisco: (Disco) -> Unit) {

    Column(
        modifier = Modifier.fillMaxSize().padding(8.dp)
    ) {


        //Titulo
        var titulo by remember { mutableStateOf("") }

        TextField(
            value = titulo,
            isError = titulo.isBlank(),
            onValueChange = { titulo = it },
            label = { Text(text = "Titulo") }
        )

        //Artista
        var artista by remember { mutableStateOf("") }

        TextField(
            value = artista,
            isError = artista.isBlank(),
            onValueChange = { artista = it },
            label = { Text(text = "artista") }
        )

        //Año
        var anyo by remember { mutableStateOf("") }

        TextField(
            value = anyo,
            isError = anyo.isBlank(),
            onValueChange = { value -> anyo = value.filter { it.isDigit() } },
            label = { Text(text = "año") },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number)
        )

        //Genero
        var genero by remember { mutableStateOf("") }

        TextField(
            value = genero,
            isError = genero.isBlank(),
            onValueChange = { genero = it },
            label = { Text("cancion") }
        )

        //Precio
        var precio by remember { mutableStateOf("") }

        TextField(
            value = precio,
            isError = precio.isBlank(),
            onValueChange = { value -> precio = value.filter { it.isDigit() || it == '.' } },
            label = { Text(text = "precio") },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Decimal)

        )

        //Duracion
        var duracion by remember { mutableStateOf("") }

        TextField(
            value = duracion,
            isError = duracion.isBlank(),
            onValueChange = { value -> duracion = value.filter { it.isDigit() } },
            label = { Text(text = "duracion") },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number)
        )



        //Switch
        var mostrarCamposAdicionales by remember {mutableStateOf(false)}
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Poner cancion")
            Switch(
                checked = mostrarCamposAdicionales,
                onCheckedChange = { mostrarCamposAdicionales = it }
            )


            //campos de la cancion
            var nomcancion by remember { mutableStateOf("") }
            var duracion_cancion by remember {mutableStateOf("")}
            var explicita by remember {mutableStateOf(false)}


        if (mostrarCamposAdicionales) {

            Column(){
                TextField(
                    value = nomcancion,
                    isError = nomcancion.isBlank(),
                    onValueChange = { nomcancion = it },
                    label = { Text("Nombre de cancion") },
                    modifier = Modifier.fillMaxWidth()
                )

                TextField(
                    value = duracion_cancion,
                    isError = duracion_cancion.isBlank(),
                    onValueChange = { value -> duracion_cancion = value.filter { it.isDigit() } },
                    label = { Text(text = "duracion") },
                    keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number)
                )

                Text("Explicita")
                Switch(checked = explicita, onCheckedChange = {explicita = it})


                Button(

                    onClick = {

                        val anyoInt = anyo.toInt()
                        val duracionInt = duracion.toInt()
                        val precioDouble = precio.toDouble()
                        val duracion_double = duracion_cancion.toDouble()
                        val listacancion = mutableListOf<Cancion>()
                      val cancion =  Cancion(number = (listacancion.size +1 ) , nombre_cancion = nomcancion, duracion_cancion = duracion_double, explicito = explicita )

                        listacancion.add(cancion)

                        val disco = Disco(
                            titulo = titulo,
                            anyo = anyoInt,
                            artista = artista,
                            duracion = duracionInt,
                            genero = genero,
                            precio = precioDouble,
                            tracks = listacancion,
                            url = "placeholder"
                        )

                        onInsertarDisco(disco)
                    },     enabled = titulo.isNotBlank() &&
                            anyo.isNotBlank() &&
                            artista.isNotBlank() &&
                            duracion.isNotBlank() &&
                            genero.isNotBlank() &&
                            precio.isNotBlank() && nomcancion.isNotBlank() && duracion_cancion.isNotBlank()

                ) {
                    Text("INSERTAR")
                }
        }
            }
        }

            //Boton
            Button(
                onClick = {
                val anyoInt = anyo.toInt()
                val duracionInt = duracion.toInt()
                val precioDouble = precio.toDouble()
                val disco = Disco(
                    titulo = titulo,
                    anyo = anyoInt,
                    artista = artista,
                    duracion = duracionInt,
                    genero = genero,
                    precio = precioDouble,
                    tracks = emptyList(),
                    url = "placeholder"
                )
                onInsertarDisco(disco)
            },     enabled = titulo.isNotBlank() &&
                        anyo.isNotBlank() &&
                        artista.isNotBlank() &&
                        duracion.isNotBlank() &&
                        genero.isNotBlank() &&
                        precio.isNotBlank()
            ) {
                Text("INSERTAR")
            }
        }
    }
