package com.zekiee.prdm_tamayo_ezequiel.ui.navigate

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.zekiee.prdm_tamayo_ezequiel.ui.screens.VideoGameFormScreen
import com.zekiee.prdm_tamayo_ezequiel.ui.screens.VideoGamesMainScreen
import com.zekiee.prdm_tamayo_ezequiel.ui.viewmodel.VideoGamesViewModel

@Composable
fun AppNavigation() {
    val viewModel: VideoGamesViewModel = viewModel()
    val backStack = rememberNavBackStack(VideoJuegosLista)

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryProvider = entryProvider {
            entry<VideoJuegosLista> {
                VideoGamesMainScreen(
                    viewModel = viewModel,
                    onIrCrear = { backStack.add(VideoJuegosForm(idJuego = null)) },
                    onIrEditar = { idSeleccionado -> backStack.add(VideoJuegosForm(idJuego = idSeleccionado)) }
                )
            }
            entry<VideoJuegosForm> { ruta ->
                val juegoAEditar = ruta.idJuego?.let { id ->
                    viewModel.obtenerJuegoPorId(id)
                }
                VideoGameFormScreen(
                    videoJuegoParaEditar = juegoAEditar,
                    onVolver = {
                        if (backStack.size > 1) {
                            backStack.removeLastOrNull()
                        }
                    },
                    viewModel = viewModel
                )
            }
        }
    )
}
