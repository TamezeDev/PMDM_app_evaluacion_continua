package com.zekiee.prdm_tamayo_ezequiel.domain.localData.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego
import kotlinx.coroutines.flow.Flow
@Dao
interface VideoJuegoDao {
    @Query("Select * from videojuegos order by id ASC")
    fun obtenerTodos(): Flow<List<Videojuego>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(videojuego: Videojuego)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarLista(videojuegos: List<Videojuego>)

    @Update
    suspend fun actualizar(videojuego: Videojuego)

    @Delete
    suspend fun eliminar(videojuego: Videojuego)

    @Query("Select COUNT(*) from videojuegos")
    suspend fun contarJuegos(): Int
}