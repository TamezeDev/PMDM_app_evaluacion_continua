package com.zekiee.prdm_tamayo_ezequiel.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.zekiee.prdm_tamayo_ezequiel.domain.data.DatosIniciales
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Categoria
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego
import com.zekiee.prdm_tamayo_ezequiel.ui.state.VideoGamesListState

class VideoGamesViewModel : ViewModel() {
    private var listaActual = DatosIniciales.videojuegosIniciales.toMutableList()
    private var siguienteId = (listaActual.maxOfOrNull { it.id } ?: 0) + 1

    val categorias: List<Categoria> = DatosIniciales.listaCategorias

    var uiState by mutableStateOf<VideoGamesListState>(
        VideoGamesListState.Exito(listaActual.toList())
    )
        private set

    var textoBusqueda by mutableStateOf("")
        private set

    var categoriaSeleccionada by mutableStateOf<Categoria?>(null)
        private set

    var mensajeAviso by mutableStateOf<String?>(null)
        private set

    var puedeDeshacer by mutableStateOf(false)
        private set

    private var ultimoJuegoBorrado: Videojuego? = null
    private var ultimaPosicionEliminado: Int = -1

    fun onCambiarTexto(texto: String) {
        textoBusqueda = texto
        filtrarVideoJuego()
    }

    fun onSeleccionarCategoria(categoria: Categoria?) {
        categoriaSeleccionada = categoria
        filtrarVideoJuego()
    }

    fun deshacerBorrado() {
        val juego = ultimoJuegoBorrado ?: return
        val posicionSegura = ultimaPosicionEliminado.coerceIn(0, listaActual.size)
        listaActual.add(posicionSegura, juego)
        limpiarAvisoSnackBar()
        filtrarVideoJuego()
    }

    fun limpiarAvisoSnackBar() {
        mensajeAviso = null
        puedeDeshacer = false
        ultimoJuegoBorrado = null
        ultimaPosicionEliminado = -1
    }

    fun eliminarVideojuego(id: Int) {
        val index = listaActual.indexOfFirst { it.id == id }
        if (index != -1) {
            ultimoJuegoBorrado = listaActual[index]
            ultimaPosicionEliminado = index
            listaActual.removeAt(index)
            puedeDeshacer = true
            mensajeAviso = "Videojuego eliminado: ${ultimoJuegoBorrado?.titulo}"
            filtrarVideoJuego()
        }
    }

    fun editarVideoJuego(videoJuegoEditado: Videojuego) {
        val index = listaActual.indexOfFirst { it.id == videoJuegoEditado.id }
        if (index != -1) {
            listaActual[index] = videoJuegoEditado
            puedeDeshacer = false
            ultimoJuegoBorrado = null
            ultimaPosicionEliminado = -1
            mensajeAviso = "Videojuego editado: ${videoJuegoEditado.titulo}"
            filtrarVideoJuego()
        }
    }

    fun aniadirVideoJuego(
        titulo: String, categoria: Categoria, horasJugadas: Int, completado: Boolean
    ) {
        val nuevoJuego = Videojuego(
            id = siguienteId++,
            titulo = titulo.trim(),
            categoria = categoria,
            horasJugadas = horasJugadas,
            completado = completado
        )
        listaActual.add(nuevoJuego)
        puedeDeshacer = false
        ultimoJuegoBorrado = null
        ultimaPosicionEliminado = -1
        mensajeAviso = "Videojuego añadido: ${nuevoJuego.titulo}"
        filtrarVideoJuego()
    }

    fun obtenerJuegoPorId(id: Int): Videojuego? = listaActual.find { it.id == id }

    private fun filtrarVideoJuego() {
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
