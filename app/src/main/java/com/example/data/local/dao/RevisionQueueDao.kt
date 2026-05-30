package com.example.data.local.dao

import androidx.room.*
import com.example.data.local.entity.RevisionQueueItem
import kotlinx.coroutines.flow.Flow

@Dao
interface RevisionQueueDao {
    @Query("SELECT * FROM revision_queue")
    fun getAllItems(): Flow<List<RevisionQueueItem>>

    @Query("SELECT * FROM revision_queue WHERE nextReviewAt <= :nowTime")
    fun getDueItems(nowTime: Long): Flow<List<RevisionQueueItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: RevisionQueueItem)

    @Query("DELETE FROM revision_queue WHERE cardId = :cardId")
    suspend fun deleteByCardId(cardId: String)
}
