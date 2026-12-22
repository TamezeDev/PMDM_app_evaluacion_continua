package com.zekiee.prdm_tamayo_ezequiel.domain.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.zekiee.prdm_tamayo_ezequiel.domain.data.DatosIniciales
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego
import com.zekiee.prdm_tamayo_ezequiel.domain.ui.state.VideoGamesListState

class VideoGamesViewModel {
    private var listaActual = DatosIniciales.videojuegosIniciales.toMutableList();
    var uiState by mutableStateOf<VideoGamesListState>(VideoGamesListState.Cargando)

    fun eliminarVideojuego(id: Int) {
        uiState = VideoGamesListState.Cargando
        listaActual.removeIf { it.id == id }
        uiState = VideoGamesListState.Exito(listaActual)
    }

    fun aniadirVideoJuego(videoJuego: Videojuego) {
        uiState = VideoGamesListState.Cargando
        listaActual.add(videoJuego)
        uiState = VideoGamesListState.Exito(listaActual)
    }
}