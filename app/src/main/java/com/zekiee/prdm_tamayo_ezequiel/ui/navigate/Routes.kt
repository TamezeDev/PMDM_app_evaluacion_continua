package com.zekiee.prdm_tamayo_ezequiel.ui.navigate

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object VideoJuegosLista : NavKey

@Serializable
data class VideoJuegosForm(val idJuego: Int? = null) : NavKey