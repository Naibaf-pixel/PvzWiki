package com.example.pvzwiki.dao
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "estadisticas")
data class EstadisticaPlanta(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val planta: String,
    val zombisDerrotados: Int
)
