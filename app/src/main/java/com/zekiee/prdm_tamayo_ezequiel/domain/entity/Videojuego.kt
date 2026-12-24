package com.zekiee.prdm_tamayo_ezequiel.domain.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "videojuegos")
data class Videojuego(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titulo: String,
    val categoria: Categoria,
    val horasJugadas: Int,
    val completado: Boolean
)

enum class Categoria {
    Accion, Aventura, RPG, Indie, Deportes, Estrategia
}
