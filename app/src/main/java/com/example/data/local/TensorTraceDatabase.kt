package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.local.dao.FlashCardProgressDao
import com.example.data.local.dao.StreakDao
import com.example.data.local.dao.DoubtHistoryDao
import com.example.data.local.dao.PatternNoteDao
import com.example.data.local.dao.RevisionQueueDao
import com.example.data.local.entity.FlashCardProgress
import com.example.data.local.entity.StreakEntry
import com.example.data.local.entity.DoubtHistoryEntity
import com.example.data.local.entity.PatternNote
import com.example.data.local.entity.RevisionQueueItem

@Database(
    entities = [
        StreakEntry::class,
        FlashCardProgress::class,
        DoubtHistoryEntity::class,
        PatternNote::class,
        RevisionQueueItem::class
    ],
    version = 2,
    exportSchema = false
)
abstract class TensorTraceDatabase : RoomDatabase() {
    abstract fun streakDao(): StreakDao
    abstract fun flashCardProgressDao(): FlashCardProgressDao
    abstract fun doubtHistoryDao(): DoubtHistoryDao
    abstract fun patternNoteDao(): PatternNoteDao
    abstract fun revisionQueueDao(): RevisionQueueDao

    companion object {
        @Volatile
        private var INSTANCE: TensorTraceDatabase? = null

        fun getDatabase(context: Context): TensorTraceDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TensorTraceDatabase::class.java,
                    "tensor_trace_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
