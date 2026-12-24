package com.zekiee.prdm_tamayo_ezequiel.domain.localData.database

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.zekiee.prdm_tamayo_ezequiel.domain.entity.Videojuego
import com.zekiee.prdm_tamayo_ezequiel.domain.localData.dao.VideoJuegoDao

@Database(entities = [Videojuego::class], version = 1, exportSchema = false)
abstract class AppDatabase() : RoomDatabase() {
    abstract fun videojuegoDao(): VideoJuegoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDataBase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder<AppDatabase>(
                    context = context.applicationContext,
                    name = context.getDatabasePath("videojuegos_db").absolutePath
                ).setDriver(BundledSQLiteDriver()).build()
                INSTANCE = instance
                instance
            }
        }
    }
}