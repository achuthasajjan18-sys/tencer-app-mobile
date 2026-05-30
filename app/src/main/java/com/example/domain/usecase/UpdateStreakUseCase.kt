package com.example.domain.usecase

import com.example.data.repository.StreakRepository
import java.time.LocalDate

class UpdateStreakUseCase(private val streakRepository: StreakRepository) {
    suspend operator fun invoke() {
        streakRepository.recordStudySession(LocalDate.now())
    }
}
