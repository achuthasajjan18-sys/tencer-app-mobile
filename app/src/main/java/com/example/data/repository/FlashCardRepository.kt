package com.example.data.repository

import com.example.data.local.dao.FlashCardProgressDao
import com.example.data.local.entity.FlashCardProgress
import com.example.data.mock.MockFlashCardData
import com.example.domain.model.FlashCardModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FlashCardRepository(private val progressDao: FlashCardProgressDao) {

    val flashCardsFlow: Flow<List<FlashCardModel>> = progressDao.getAllProgress()
        .map { progressList ->
            val progressMap = progressList.associateBy { it.cardId }
            MockFlashCardData.cards.map { card ->
                val progress = progressMap[card.id]
                if (progress != null) {
                    card.copy(isMastered = progress.isMastered)
                } else {
                    card
                }
            }
        }

    suspend fun markAsMastered(cardId: String) {
        progressDao.saveProgress(FlashCardProgress(cardId = cardId, isMastered = true, isSkipped = false))
    }

    suspend fun skipCard(cardId: String) {
        progressDao.saveProgress(FlashCardProgress(cardId = cardId, isMastered = false, isSkipped = true))
    }

    suspend fun resetProgress() {
        progressDao.clearAllProgress()
    }
}
