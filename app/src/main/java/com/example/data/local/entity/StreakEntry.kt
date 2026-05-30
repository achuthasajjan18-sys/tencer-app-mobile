package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "streak_entries")
data class StreakEntry(
    @PrimaryKey val dateString: String, // "yyyy-MM-dd"
    val studied: Boolean = true
)
