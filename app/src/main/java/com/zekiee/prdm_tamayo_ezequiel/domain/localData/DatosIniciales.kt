package com.zekiee.prdm_tamayo_ezequiel.domain.localData

import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Categoria
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego

object DatosIniciales {
    val videojuegosIniciales = listOf<Videojuego>(
        Videojuego(1, "The Legend of Zelda: Ocarina of time", Categoria.Aventura, 95, true),
        Videojuego(2, "Elden Ring", Categoria.RPG, 120, true),
        Videojuego(3, "Hollow Knight", Categoria.Indie, 38, false),
        Videojuego(4, "God of War Ragnarok", Categoria.Accion, 18, false),
        Videojuego(5, "Civilization VI", Categoria.Estrategia, 45, false),
        Videojuego(6, "EA Sport FC 25", Categoria.Deportes, 22, false),
        Videojuego(7, "Red Dead Redemption 2", Categoria.Aventura, 80, true),
        Videojuego(8, "The Witcher 3: Wild Hunt", Categoria.RPG, 110, true),
        Videojuego(9, "Celeste", Categoria.Indie, 15, false),
        Videojuego(10, "Doom Eternal", Categoria.Accion, 20, false),
        Videojuego(11, "Age of Empires IV", Categoria.Estrategia, 60, true),
        Videojuego(12, "NBA 2K25", Categoria.Deportes, 35, false),
        Videojuego(13, "Uncharted 4: El Desenlace del Ladrón", Categoria.Aventura, 25, true),
        Videojuego(14, "Baldur's Gate 3", Categoria.RPG, 130, true),
        Videojuego(15, "Hades", Categoria.Indie, 50, false)
    )
    val listaCategorias: List<Categoria> = listOf(
        Categoria.Accion,
        Categoria.Deportes,
        Categoria.Indie,
        Categoria.Aventura,
        Categoria.Estrategia,
        Categoria.RPG
    )
}