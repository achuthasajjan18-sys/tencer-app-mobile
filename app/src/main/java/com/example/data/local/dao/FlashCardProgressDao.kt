package com.example.data.local.dao

import androidx.room.*
import com.example.data.local.entity.FlashCardProgress
import kotlinx.coroutines.flow.Flow

@Dao
interface FlashCardProgressDao {
    @Query("SELECT * FROM flashcard_progress")
    fun getAllProgress(): Flow<List<FlashCardProgress>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProgress(progress: FlashCardProgress)

    @Query("DELETE FROM flashcard_progress")
    suspend fun clearAllProgress()
}
