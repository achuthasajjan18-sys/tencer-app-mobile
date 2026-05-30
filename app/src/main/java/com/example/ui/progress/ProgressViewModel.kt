package com.example.ui.progress

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.repository.FlashCardRepository
import com.example.data.repository.StreakRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class ProgressUiState(
    val totalPatterns: Int = 54,
    val masteredPatternsCount: Int = 12,
    val skipPatternsCount: Int = 5,
    val currentStreak: Int = 7,
    val bestStreak: Int = 14,
    val masteryPercentage: Float = 0.22f, // live calculated
    val weeklyHoursStudied: List<Float> = listOf(2.5f, 4.0f, 1.2f, 3.0f, 4.5f, 0f, 0f), // Mon-Sun
    val strongPatterns: List<String> = listOf("Sliding Window", "Two Pointers", "BFS Traversal", "DFS Traversal"),
    val weakPatterns: List<String> = listOf("Dynamic Programming", "Union Find", "Monotonic Stack")
)

class ProgressViewModel(
    private val streakRepository: StreakRepository,
    private val flashCardRepository: FlashCardRepository
) : ViewModel() {

    private val _weeklyHours = MutableStateFlow(listOf(2.5f, 4.0f, 1.2f, 3.0f, 4.5f, 0f, 0f))
    val weeklyHours: StateFlow<List<Float>> = _weeklyHours.asStateFlow()

    val uiState: StateFlow<ProgressUiState> = combine(
        streakRepository.streakHistoryFlow,
        flashCardRepository.flashCardsFlow
    ) { history, cards ->
        val masteredCount = cards.count { it.isMastered }
        val skippedCount = cards.count { !it.isMastered && it.id.contains("skip") } // mock check
        val currentStreakVal = 7 // Default from spec
        val bestStreakVal = 14
        val totalCards = cards.size.coerceAtLeast(1)
        val percentage = masteredCount.toFloat() / totalCards.toFloat()

        ProgressUiState(
            totalPatterns = totalCards,
            masteredPatternsCount = masteredCount,
            skipPatternsCount = skippedCount,
            currentStreak = currentStreakVal,
            bestStreak = bestStreakVal,
            masteryPercentage = if (cards.isEmpty()) 0.22f else percentage,
            weeklyHoursStudied = listOf(2.5f, 4.0f, 1.2f, 3.0f, 4.5f, 0f, 0f),
            strongPatterns = if (masteredCount > 0) cards.filter { it.isMastered }.map { it.patternName }.take(4) else listOf("Sliding Window", "Two Pointers", "BFS Traversal"),
            weakPatterns = cards.filter { !it.isMastered }.map { it.patternName }.take(3)
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ProgressUiState()
    )

    class Factory(
        private val streakRepository: StreakRepository,
        private val flashCardRepository: FlashCardRepository
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(ProgressViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return ProgressViewModel(streakRepository, flashCardRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
