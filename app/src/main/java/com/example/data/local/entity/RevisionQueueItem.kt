package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "revision_queue")
data class RevisionQueueItem(
    @PrimaryKey val cardId: String,
    val nextReviewAt: Long,
    val interval: Int,       // days until next review
    val reviewCount: Int = 0
)
