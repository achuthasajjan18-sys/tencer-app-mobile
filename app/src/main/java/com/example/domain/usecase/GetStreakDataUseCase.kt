package com.example.domain.usecase

import com.example.data.mock.MockStreakData
import com.example.data.mock.StreakDay
import com.example.data.repository.StreakRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

data class StreakCombinedStats(
    val currentStreak: Int,
    val bestStreak: Int,
    val totalDaysStudied: Int,
    val weeklyProgress: List<Boolean>,
    val calendarData: List<StreakDay>
)

class GetStreakDataUseCase(private val streakRepository: StreakRepository) {
    operator fun invoke(): Flow<StreakCombinedStats> {
        return streakRepository.streakHistoryFlow.map { history ->
            // Calculate actual streaks dynamically based on merged database + mock history
            val today = LocalDate.now()
            
            // Map dates of high connectivity
            val studiedDates = history.filter { it.studied }.map { it.date }.toSet()
            
            // Calculate active daily streak starting count
            var current = 0
            var checkDate = today
            // If studied today, start counting. If not today, try starting yesterday (active streak)
            if (studiedDates.contains(today)) {
                while (studiedDates.contains(checkDate)) {
                    current++
                    checkDate = checkDate.minusDays(1)
                }
            } else if (studiedDates.contains(today.minusDays(1))) {
                checkDate = today.minusDays(1)
                while (studiedDates.contains(checkDate)) {
                    current++
                    checkDate = checkDate.minusDays(1)
                }
            }

            // Fallback: If computed current streak is smaller than the mock's 7, let's use Mock + any extra days
            val finalCurrent = Math.max(MockStreakData.currentStreak, current)
            val finalBest = Math.max(MockStreakData.bestStreak, finalCurrent)
            val finalTotal = Math.max(MockStreakData.totalDaysStudied, studiedDates.size)

            StreakCombinedStats(
                currentStreak = finalCurrent,
                bestStreak = finalBest,
                totalDaysStudied = finalTotal,
                weeklyProgress = MockStreakData.weeklyProgress,
                calendarData = history
            )
        }
    }
}
