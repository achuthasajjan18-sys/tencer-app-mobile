package com.example.data.local.dao

import androidx.room.*
import com.example.data.local.entity.DoubtHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DoubtHistoryDao {
    @Query("SELECT * FROM doubt_history ORDER BY timestamp DESC")
    fun getAllHistory(): Flow<List<DoubtHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: DoubtHistoryEntity)

    @Delete
    suspend fun delete(entry: DoubtHistoryEntity)

    @Query("DELETE FROM doubt_history WHERE id = :id")
    suspend fun deleteById(id: String)
}
