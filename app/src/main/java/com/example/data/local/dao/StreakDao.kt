package com.example.data.local.dao

import androidx.room.*
import com.example.data.local.entity.StreakEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface StreakDao {
    @Query("SELECT * FROM streak_entries ORDER BY dateString ASC")
    fun getAllStreakEntries(): Flow<List<StreakEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStreakEntry(entry: StreakEntry)

    @Query("SELECT * FROM streak_entries ORDER BY dateString DESC LIMIT 1")
    suspend fun getLatestStreakEntry(): StreakEntry?
}
