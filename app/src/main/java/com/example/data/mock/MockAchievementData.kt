package com.example.data.mock

import com.example.domain.model.Achievement
import com.example.domain.model.AchievementCategory

object MockAchievementData {
    val achievements = listOf(
        Achievement(
            id = "firstSpark",
            title = "First Spark",
            description = "Complete first day streak",
            icon = "🔥",
            isUnlocked = true,
            unlockedAt = System.currentTimeMillis() - 86400000 * 6,
            category = AchievementCategory.STREAKS
        ),
        Achievement(
            id = "onFire",
            title = "On Fire",
            description = "7-day streak",
            icon = "🔥🔥",
            isUnlocked = true,
            unlockedAt = System.currentTimeMillis(),
            category = AchievementCategory.STREAKS
        ),
        Achievement(
            id = "unstoppable",
            title = "Unstoppable",
            description = "30-day streak",
            icon = "💥",
            isUnlocked = false,
            category = AchievementCategory.STREAKS
        ),
        Achievement(
            id = "cardShark",
            title = "Card Shark",
            description = "Master 10 flashcards",
            icon = "🃏",
            isUnlocked = true,
            unlockedAt = System.currentTimeMillis() - 86400000 * 3,
            category = AchievementCategory.FLASHCARDS
        ),
        Achievement(
            id = "patternHunter",
            title = "Pattern Hunter",
            description = "Master 27 flashcards",
            icon = "🎯",
            isUnlocked = false,
            category = AchievementCategory.FLASHCARDS
        ),
        Achievement(
            id = "patternMaster",
            title = "Pattern Master",
            description = "Master all 54 flashcards",
            icon = "👑",
            isUnlocked = false,
            category = AchievementCategory.FLASHCARDS
        ),
        Achievement(
            id = "firstWatch",
            title = "First Watch",
            description = "Watch first animation",
            icon = "🎬",
            isUnlocked = true,
            unlockedAt = System.currentTimeMillis() - 86400000 * 2,
            category = AchievementCategory.ANIMATION
        ),
        Achievement(
            id = "visualLearner",
            title = "Visual Learner",
            description = "Watch 10 animations",
            icon = "💡",
            isUnlocked = false,
            category = AchievementCategory.ANIMATION
        ),
        Achievement(
            id = "curiousMind",
            title = "Curious Mind",
            description = "Ask first doubt",
            icon = "💬",
            isUnlocked = true,
            unlockedAt = System.currentTimeMillis() - 86400000 * 1,
            category = AchievementCategory.DOUBT
        ),
        Achievement(
            id = "deepDiver",
            title = "Deep Diver",
            description = "Ask 20 doubts",
            icon = "🌊",
            isUnlocked = false,
            category = AchievementCategory.DOUBT
        ),
        Achievement(
            id = "planner",
            title = "Planner",
            description = "Complete a full study week",
            icon = "📅",
            isUnlocked = false,
            category = AchievementCategory.GENERAL
        ),
        Achievement(
            id = "tensorTracePro",
            title = "Tensor Trace Pro",
            description = "Unlock 10 other achievements",
            icon = "🏆",
            isUnlocked = false,
            category = AchievementCategory.GENERAL
        )
    )
}
