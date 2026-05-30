package com.example.ui.streaks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.mock.StreakDay
import com.example.domain.usecase.GetStreakDataUseCase
import com.example.domain.usecase.UpdateStreakUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class StreakUiState(
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val totalDaysStudied: Int = 0,
    val weeklyProgress: List<Boolean> = emptyList(),
    val calendarData: List<StreakDay> = emptyList()
)

class StreakViewModel(
    private val getStreakDataUseCase: GetStreakDataUseCase,
    private val updateStreakUseCase: UpdateStreakUseCase
) : ViewModel() {

    val uiState: StateFlow<StreakUiState> = getStreakDataUseCase()
        .combine(MutableStateFlow(true)) { stats, _ ->
            StreakUiState(
                currentStreak = stats.currentStreak,
                bestStreak = stats.bestStreak,
                totalDaysStudied = stats.totalDaysStudied,
                weeklyProgress = stats.weeklyProgress,
                calendarData = stats.calendarData
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = StreakUiState()
        )

    fun recordStudyToday() {
        viewModelScope.launch {
            updateStreakUseCase()
        }
    }

    class Factory(
        private val getStreakDataUseCase: GetStreakDataUseCase,
        private val updateStreakUseCase: UpdateStreakUseCase
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return StreakViewModel(getStreakDataUseCase, updateStreakUseCase) as T
        }
    }
}
