package com.example.data.mock

import java.time.LocalDate

data class StreakDay(val date: LocalDate, val studied: Boolean)

object MockStreakData {
    val currentStreak = 7
    val bestStreak = 14
    val totalDaysStudied = 47
    val weeklyProgress = listOf(true, true, true, true, true, false, false) // Mon-Sun
    
    val calendarData: List<StreakDay> by lazy {
        val today = LocalDate.now()
        // Studied on days: 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 14, 15, 16, 17, 18, 21, 22, 23, 24, 25, 28, 29, 30
        (1..30).map { dayIndex ->
            // Let's count backwards from today to get 30 days
            val date = today.minusDays((30 - dayIndex).toLong())
            val studied = listOf(
                1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 14, 15, 16, 17, 18, 21, 22, 23, 24, 25, 28, 29, 30
            ).contains(dayIndex)
            StreakDay(date = date, studied = studied)
        }
    }
}
