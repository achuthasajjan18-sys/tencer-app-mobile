package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "doubt_history")
data class DoubtHistoryEntity(
    @PrimaryKey val id: String,
    val question: String,
    val answer: String,
    val patternTag: String?,
    val timestamp: Long
)
