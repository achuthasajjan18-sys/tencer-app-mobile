package com.example.data.repository

import com.example.data.local.dao.DoubtHistoryDao
import com.example.data.local.entity.DoubtHistoryEntity
import kotlinx.coroutines.flow.Flow

class DoubtRepository(private val doubtHistoryDao: DoubtHistoryDao) {
    val allHistory: Flow<List<DoubtHistoryEntity>> = doubtHistoryDao.getAllHistory()

    suspend fun saveDoubt(question: String, answer: String, patternTag: String? = null) {
        val entry = DoubtHistoryEntity(
            id = java.util.UUID.randomUUID().toString(),
            question = question,
            answer = answer,
            patternTag = patternTag,
            timestamp = System.currentTimeMillis()
        )
        doubtHistoryDao.insert(entry)
    }

    suspend fun deleteDoubt(entry: DoubtHistoryEntity) {
        doubtHistoryDao.delete(entry)
    }

    suspend fun deleteDoubtById(id: String) {
        doubtHistoryDao.deleteById(id)
    }
}
