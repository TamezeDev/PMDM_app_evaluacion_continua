package com.zekiee.prdm_tamayo_ezequiel.ui.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Categoria
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego
import com.zekiee.prdm_tamayo_ezequiel.domain.localData.DatosIniciales
import com.zekiee.prdm_tamayo_ezequiel.domain.localData.database.AppDatabase
import com.zekiee.prdm_tamayo_ezequiel.ui.state.VideoGamesListState
import kotlinx.coroutines.launch

class VideoGamesViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDataBase(application).videojuegoDao()
    private var listaActual: List<Videojuego> = emptyList()

    val categorias: List<Categoria> = DatosIniciales.listaCategorias

    var uiState by mutableStateOf<VideoGamesListState>(VideoGamesListState.Cargando)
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

    init {
        viewModelScope.launch {
            if (dao.contarJuegos() == 0) {
                val listaInicial = DatosIniciales.videojuegosIniciales.map { it.copy(id = 0) }
                dao.insertarLista(listaInicial)
            }

            dao.obtenerTodos().collect { juegosDesdeBD ->
                listaActual = juegosDesdeBD
                filtrarVideoJuego()
            }
        }
    }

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
        limpiarAvisoSnackBar()
        viewModelScope.launch {
            dao.insertar(juego)
        }
    }

    fun limpiarAvisoSnackBar() {
        mensajeAviso = null
        puedeDeshacer = false
        ultimoJuegoBorrado = null
    }

    fun eliminarVideojuego(id: Int) {
        val juego = listaActual.find { it.id == id } ?: return
        ultimoJuegoBorrado = juego
        puedeDeshacer = true
        mensajeAviso = "Videojuego eliminado: ${juego.titulo}"
        viewModelScope.launch {
            dao.eliminar(juego)
        }
    }

    fun editarVideoJuego(videoJuegoEditado: Videojuego) {
        puedeDeshacer = false
        ultimoJuegoBorrado = null
        mensajeAviso = "Videojuego editado: ${videoJuegoEditado.titulo}"
        viewModelScope.launch {
            dao.actualizar(videoJuegoEditado)
        }
    }

    fun aniadirVideoJuego(
        titulo: String, categoria: Categoria, horasJugadas: Int, completado: Boolean
    ) {
        val nuevoJuego = Videojuego(
            id = 0, // Room genera el ID con autoGenerate = true
            titulo = titulo.trim(),
            categoria = categoria,
            horasJugadas = horasJugadas,
            completado = completado
        )
        puedeDeshacer = false
        ultimoJuegoBorrado = null
        mensajeAviso = "Videojuego añadido: ${nuevoJuego.titulo}"
        viewModelScope.launch {
            dao.insertar(nuevoJuego)
        }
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
