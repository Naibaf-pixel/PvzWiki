package com.example.pvzwiki.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface EstadisticaDao {
    @Insert
    suspend fun insertar(est: EstadisticaPlanta)

    @Query("SELECT * FROM estadisticas")
    suspend fun obtenerTodas(): List<EstadisticaPlanta>
}
