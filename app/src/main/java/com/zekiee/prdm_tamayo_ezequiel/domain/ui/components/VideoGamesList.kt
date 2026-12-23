package com.zekiee.prdm_tamayo_ezequiel.domain.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego

@Composable
fun VideoGamesList(
    videoGames: List<Videojuego>,
    onEditar: (videojuego: Videojuego) -> Unit,
    onEliminar: (id: Int) -> Unit
) {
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