package com.example.ui.achievements

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.mock.MockAchievementData
import com.example.domain.model.Achievement
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AchievementViewModel : ViewModel() {

    private val _achievements = MutableStateFlow<List<Achievement>>(MockAchievementData.achievements)
    val achievements: StateFlow<List<Achievement>> = _achievements.asStateFlow()

    private val _recentlyUnlocked = MutableStateFlow<Achievement?>(null)
    val recentlyUnlocked: StateFlow<Achievement?> = _recentlyUnlocked.asStateFlow()

    fun unlockAchievement(id: String) {
        viewModelScope.launch {
            val updated = _achievements.value.map { ach ->
                if (ach.id == id && !ach.isUnlocked) {
                    val newAch = ach.copy(isUnlocked = true, unlockedAt = System.currentTimeMillis())
                    _recentlyUnlocked.value = newAch
                    newAch
                } else {
                    ach
                }
            }
            _achievements.value = updated
        }
    }

    fun dismissUnlockDialog() {
        _recentlyUnlocked.value = null
    }
}
