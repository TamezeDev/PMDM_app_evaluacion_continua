package com.zekiee.prdm_tamayo_ezequiel.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.zekiee.prdm_tamayo_ezequiel.ui.components.SearchVideoGameBox
import com.zekiee.prdm_tamayo_ezequiel.ui.components.VideoGamesList
import com.zekiee.prdm_tamayo_ezequiel.ui.state.VideoGamesListState
import com.zekiee.prdm_tamayo_ezequiel.ui.viewmodel.VideoGamesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VideoGamesMainScreen(
    viewModel: VideoGamesViewModel = viewModel(),
    onIrCrear: () -> Unit,
    onIrEditar: (idSeleccionado: Int) -> Unit
) {
    val uiState = viewModel.uiState
    val mensaje = viewModel.mensajeAviso
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(mensaje) {
        if (mensaje != null) {
            val esBorrado = viewModel.puedeDeshacer
            val resultado = snackbarHostState.showSnackbar(
                message = mensaje,
                actionLabel = if (esBorrado) "Deshacer" else null,
                duration = SnackbarDuration.Short
            )
            if (resultado == SnackbarResult.ActionPerformed) viewModel.deshacerBorrado()
            viewModel.limpiarAvisoSnackBar()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        contentColor = MaterialTheme.colorScheme.primary,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Videojuegos",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }, colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { onIrCrear() }) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Añadir videojuego"
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            SearchVideoGameBox(
                textSearch = viewModel.textoBusqueda,
                onCambiarTexto = { viewModel.onCambiarTexto(it) },
                categorias = viewModel.categorias,
                categoriaSeleccionada = viewModel.categoriaSeleccionada,
                onFiltrarCategoria = { viewModel.onSeleccionarCategoria(it) }
            )
            when (uiState) {
                is VideoGamesListState.Cargando -> Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp), Alignment.Center
                ) { CircularProgressIndicator() }

                is VideoGamesListState.Error -> Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(uiState.mensaje)
                }

                is VideoGamesListState.Exito -> {
                    VideoGamesList(
                        uiState.videojuegos,
                        hayFiltrosActivos = viewModel.textoBusqueda.isBlank() || viewModel.categoriaSeleccionada != null,
                        onEditar = { (idJuego) -> onIrEditar(idJuego) },
                        onEliminar = { viewModel.eliminarVideojuego(it) })

                }
            }
        }

    }
}


@Preview(showBackground = true)
@Composable
fun VideoGamesMainScreenPreview() {
    VideoGamesMainScreen(onIrCrear = {}, onIrEditar = {})
}