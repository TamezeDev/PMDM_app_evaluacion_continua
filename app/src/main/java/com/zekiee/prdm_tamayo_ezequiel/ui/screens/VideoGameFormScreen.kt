package com.zekiee.prdm_tamayo_ezequiel.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego
import com.zekiee.prdm_tamayo_ezequiel.ui.components.VideojuegoForm
import com.zekiee.prdm_tamayo_ezequiel.ui.viewmodel.VideoGamesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VideoGameFormScreen(
    videoJuegoParaEditar: Videojuego?,
    onVolver: () -> Unit,
    viewModel: VideoGamesViewModel = viewModel()
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = if (videoJuegoParaEditar != null) "Editar Videojuego" else "Nuevo Videojuego",
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            VideojuegoForm(
                videojuegoParaEditar = videoJuegoParaEditar,
                categorias = viewModel.categorias,
                onCancelar = onVolver,
                onGuardar = { titulo, categoria, horasJugadas, completado ->
                    if (videoJuegoParaEditar == null) {
                        viewModel.aniadirVideoJuego(titulo, categoria, horasJugadas, completado)
                    } else {
                        viewModel.editarVideoJuego(
                            videoJuegoParaEditar.copy(
                                titulo = titulo,
                                categoria = categoria,
                                horasJugadas = horasJugadas,
                                completado = completado
                            )
                        )
                    }
                    onVolver()
                })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VideoGameFormScreenPreview() {
//    VideoGameFormScreen()
}