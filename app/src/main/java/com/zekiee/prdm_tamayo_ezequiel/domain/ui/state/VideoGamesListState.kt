package com.zekiee.prdm_tamayo_ezequiel.domain.ui.state

import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego

sealed interface VideoGamesListState {
    data object Cargando : VideoGamesListState
    data class Exito(val videojuegos: List<Videojuego>) : VideoGamesListState
    data class Error(val mensaje: String) : VideoGamesListState
}