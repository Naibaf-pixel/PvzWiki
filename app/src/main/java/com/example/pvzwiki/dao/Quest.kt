package com.example.pvzwiki.dao

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import java.util.Date

@Entity(tableName = "quests")
@TypeConverters(Converters::class)
data class Quest(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String,
    val requirements: String,
    @ColumnInfo(name = "created_At") val createdAt: Date = Date()
)