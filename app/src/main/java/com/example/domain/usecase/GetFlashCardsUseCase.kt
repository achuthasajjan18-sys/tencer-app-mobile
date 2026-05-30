package com.example.domain.usecase

import com.example.data.repository.FlashCardRepository
import com.example.domain.model.FlashCardModel
import kotlinx.coroutines.flow.Flow

class GetFlashCardsUseCase(private val repository: FlashCardRepository) {
    operator fun invoke(): Flow<List<FlashCardModel>> = repository.flashCardsFlow

    suspend fun markAsMastered(cardId: String) {
        repository.markAsMastered(cardId)
    }

    suspend fun skipCard(cardId: String) {
        repository.skipCard(cardId)
    }

    suspend fun resetDeckProgress() {
        repository.resetProgress()
    }
}
