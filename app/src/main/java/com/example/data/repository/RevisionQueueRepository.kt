package com.example.data.repository

import com.example.data.local.dao.RevisionQueueDao
import com.example.data.local.entity.RevisionQueueItem
import kotlinx.coroutines.flow.Flow

class RevisionQueueRepository(private val revisionQueueDao: RevisionQueueDao) {
    val allQueueItems: Flow<List<RevisionQueueItem>> = revisionQueueDao.getAllItems()

    fun getDueItemsFlow(nowTime: Long): Flow<List<RevisionQueueItem>> {
        return revisionQueueDao.getDueItems(nowTime)
    }

    suspend fun addToQueue(item: RevisionQueueItem) {
        revisionQueueDao.insert(item)
    }

    suspend fun removeFromQueue(cardId: String) {
        revisionQueueDao.deleteByCardId(cardId)
    }
}
