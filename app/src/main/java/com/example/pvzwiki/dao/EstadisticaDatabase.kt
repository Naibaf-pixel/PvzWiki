package com.example.pvzwiki.dao

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [EstadisticaPlanta::class], version = 1)
abstract class EstadisticaDatabase : RoomDatabase() {
    abstract fun estadisticaDao(): EstadisticaDao

    companion object {
        @Volatile private var INSTANCE: EstadisticaDatabase? = null

        fun getDatabase(context: Context): EstadisticaDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    EstadisticaDatabase::class.java,
                    "estadistica_database"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
