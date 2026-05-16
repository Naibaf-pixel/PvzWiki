package com.example.pvzwiki.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestDao {
    @Insert
    suspend fun insertQuestion(user: Quest)

    @Update
    suspend fun updateQuestion(user: Quest)

    @Delete
    suspend fun deleteQuestion(user: Quest)

    @Query("SELECT * FROM quests")
    fun getAllQuests(): Flow<List<Quest>>
}