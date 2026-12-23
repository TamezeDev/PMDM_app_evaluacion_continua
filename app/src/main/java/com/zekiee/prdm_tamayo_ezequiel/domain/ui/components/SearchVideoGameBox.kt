package com.zekiee.prdm_tamayo_ezequiel.domain.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Categoria

@Composable
fun SearchVideoGameBox(
    textSearch: String,
    onCambiarTexto: (text: String) -> Unit,
    categorias: List<Categoria>,
    onFiltrarCategoria: (categoria: Categoria?) -> Unit
) {
    var expandido by rememberSaveable { mutableStateOf(false) }
    var categoriaSeleccionada by rememberSaveable { mutableStateOf<Categoria?>(null) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        TextField(
            value = textSearch,
            modifier = Modifier.fillMaxWidth(),
            onValueChange = onCambiarTexto,
            placeholder = { Text("Busca tu videojuego") },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                unfocusedIndicatorColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Transparent
            )
        )

        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(let { 16.dp }),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Text(
                "Filtrar categoría: ",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.width(8.dp))
            Box {
                OutlinedButton(onClick = { expandido = true }) {
                    Text(text = categoriaSeleccionada?.name ?: "Todas")
                }
                DropdownMenu(
                    expanded = expandido,
                    onDismissRequest = { expandido = false },
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    DropdownMenuItem(text = { Text("Todas") }, onClick = {
                        categoriaSeleccionada = null
                        expandido = false
                        onFiltrarCategoria(null)
                    })

                    categorias.forEach { categoria ->
                        DropdownMenuItem(text = { Text(categoria.toString()) }, onClick = {
                            categoriaSeleccionada = categoria
                            expandido = false
                            onFiltrarCategoria(categoria)
                        })
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SearchVideoGameBox() {
    SearchVideoGameBox(
        textSearch = "", onCambiarTexto = {}, categorias = listOf(
            Categoria.Aventura, Categoria.Estrategia, Categoria.RPG
        ), onFiltrarCategoria = {})
}
