package com.example.data.local.dao

import androidx.room.*
import com.example.data.local.entity.PatternNote
import kotlinx.coroutines.flow.Flow

@Dao
interface PatternNoteDao {
    @Query("SELECT * FROM pattern_notes ORDER BY updatedAt DESC")
    fun getAllNotes(): Flow<List<PatternNote>>

    @Query("SELECT * FROM pattern_notes WHERE patternId = :patternId LIMIT 1")
    suspend fun getNoteByPattern(patternId: String): PatternNote?

    @Query("SELECT * FROM pattern_notes WHERE patternId = :patternId LIMIT 1")
    fun getNoteByPatternFlow(patternId: String): Flow<PatternNote?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(note: PatternNote)

    @Delete
    suspend fun delete(note: PatternNote)

    @Query("DELETE FROM pattern_notes WHERE id = :id")
    suspend fun deleteById(id: String)
}
