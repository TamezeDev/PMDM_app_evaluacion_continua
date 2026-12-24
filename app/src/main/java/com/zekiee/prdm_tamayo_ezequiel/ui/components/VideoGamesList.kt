package com.zekiee.prdm_tamayo_ezequiel.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego

@Composable
fun VideoGamesList(
    videoGames: List<Videojuego>,
    hayFiltrosActivos: Boolean,
    onEditar: (videojuego: Videojuego) -> Unit,
    onEliminar: (id: Int) -> Unit
) {
    if (videoGames.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (hayFiltrosActivos) {
                    "No hay videojuegos que coincidan con la búsqueda o categoría."
                } else {
                    "Todavía no has añadido ningún videojuego."
                },
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items = videoGames, key = { it.id }) { videojuego ->
            VideoGameItem(videojuego, { onEditar(videojuego) }, { onEliminar(videojuego.id) })
        }
    }
}
