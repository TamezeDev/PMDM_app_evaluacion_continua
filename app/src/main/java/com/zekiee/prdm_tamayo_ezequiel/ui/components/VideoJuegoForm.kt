package com.zekiee.prdm_tamayo_ezequiel.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Categoria
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego

@Composable
fun VideojuegoForm(
    videojuegoParaEditar: Videojuego?,
    categorias: List<Categoria>,
    onCancelar: () -> Unit,
    onGuardar: (
        titulo: String, categoria: Categoria, horasJugadas: Int, completado: Boolean
    ) -> Unit
) {
    var expandido by rememberSaveable { mutableStateOf(false) }
    var titulo by rememberSaveable { mutableStateOf(videojuegoParaEditar?.titulo ?: "") }
    var categoriaSeleccionada by rememberSaveable {
        mutableStateOf(videojuegoParaEditar?.categoria ?: categorias.first())
    }
    var horasJugadas by rememberSaveable {
        mutableStateOf(videojuegoParaEditar?.horasJugadas?.toString() ?: "")
    }
    var completado by rememberSaveable { mutableStateOf(videojuegoParaEditar?.completado ?: false) }
    var intentoGuardar by rememberSaveable { mutableStateOf(false) }

    val tituloInvalido = titulo.isBlank()
    val horasParsed = horasJugadas.toIntOrNull()
    val horasInvalidas = horasParsed == null || horasParsed < 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título del videojuego") },
            singleLine = true,
            isError = intentoGuardar && tituloInvalido,
            supportingText = if (intentoGuardar && tituloInvalido) {
                { Text("El título no puede estar vacío") }
            } else {
                null
            }
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Categoría: ", style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.width(8.dp))
            Box {
                OutlinedButton(onClick = { expandido = true }) {
                    Text(categoriaSeleccionada.toString())
                }
                DropdownMenu(
                    expanded = expandido,
                    onDismissRequest = { expandido = false },
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    categorias.forEach { categoria ->
                        DropdownMenuItem(text = { Text(categoria.name) }, onClick = {
                            categoriaSeleccionada = categoria
                            expandido = false
                        })
                    }
                }
            }
        }

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = horasJugadas,
            onValueChange = { textoNuevo ->
                if (textoNuevo.all { it.isDigit() }) {
                    horasJugadas = textoNuevo
                }
            },
            label = { Text("Horas jugadas") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = intentoGuardar && horasInvalidas,
            supportingText = if (intentoGuardar && horasInvalidas) {
                {
                    Text(
                        if (horasJugadas.isBlank()) "Introduce las horas jugadas"
                        else "Introduce un número entero válido"
                    )
                }
            } else {
                null
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Videojuego completado", style = MaterialTheme.typography.bodyMedium)
            Switch(
                checked = completado,
                onCheckedChange = { completado = it }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onCancelar,
                modifier = Modifier.weight(1f)
            ) {
                Text("Cancelar")
            }
            Button(
                onClick = {
                    intentoGuardar = true
                    if (!tituloInvalido && !horasInvalidas && horasParsed != null) {
                        onGuardar(titulo.trim(), categoriaSeleccionada, horasParsed, completado)
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text(if (videojuegoParaEditar == null) "Añadir" else "Guardar")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VideoJuegoFormPreview() {
    VideojuegoForm(
        videojuegoParaEditar = null,
        categorias = listOf(Categoria.Estrategia, Categoria.Aventura, Categoria.RPG),
        onCancelar = {},
        onGuardar = { _, _, _, _ -> }
    )
}
