package com.example.domain.model

enum class AchievementCategory { STREAKS, FLASHCARDS, ANIMATION, DOUBT, GENERAL }

data class Achievement(
    val id: String,
    val title: String,
    val description: String,
    val icon: String,         // emoji representation
    val isUnlocked: Boolean,
    val unlockedAt: Long? = null,
    val category: AchievementCategory
)
