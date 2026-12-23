package com.zekiee.prdm_tamayo_ezequiel.domain.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.zekiee.prdm_tamayo_ezequiel.domain.data.DatosIniciales
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Categoria
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego
import com.zekiee.prdm_tamayo_ezequiel.domain.ui.state.VideoGamesListState

class VideoGamesViewModel : ViewModel() {
    private var listaActual = DatosIniciales.videojuegosIniciales.toMutableList()
    val categorias: List<Categoria> = DatosIniciales.listaCategorias
    var uiState by mutableStateOf<VideoGamesListState>(VideoGamesListState.Exito(listaActual))
        private set

    var textoBusqueda by mutableStateOf("")
        private set

    var categoriaSeleccionada by mutableStateOf<Categoria?>(null)
        private set


    fun onCambiarTexto(texto: String) {
        textoBusqueda = texto
        filtrarVideoJuego()
    }

    fun onSeleccionarCategoria(categoria: Categoria?) {
        categoriaSeleccionada = categoria
        filtrarVideoJuego()
    }

    fun eliminarVideojuego(id: Int) {
        uiState = VideoGamesListState.Cargando
        listaActual.removeIf { it.id == id }
        filtrarVideoJuego()
    }

    fun aniadirVideoJuego(videoJuego: Videojuego) {
        uiState = VideoGamesListState.Cargando
        listaActual.add(videoJuego)
        filtrarVideoJuego()
    }

    fun filtrarVideoJuego() {
        val listaFiltrada = listaActual.filter { juego ->
            val coincideTexto =
                textoBusqueda.isBlank() || juego.titulo.contains(textoBusqueda, ignoreCase = true)
            val coincideCategoria =
                categoriaSeleccionada == null || juego.categoria == categoriaSeleccionada

            coincideTexto && coincideCategoria
        }
        uiState = VideoGamesListState.Exito(listaFiltrada)
    }
}