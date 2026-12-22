package com.zekiee.prdm_tamayo_ezequiel.domain.entity

data class Videojuego(
    val id: Int,
    val titulo: String,
    val categoria: Categoria,
    val horasJugadas: Int,
    val completado: Boolean
)

enum class Categoria {
    Accion, Aventura, RPG, Indie, Deportes, Estrategia
}
