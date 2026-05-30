package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "flashcard_progress")
data class FlashCardProgress(
    @PrimaryKey val cardId: String,
    val isMastered: Boolean,
    val isSkipped: Boolean = false
)
