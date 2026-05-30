package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "pattern_notes")
data class PatternNote(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val patternId: String,
    val patternName: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
