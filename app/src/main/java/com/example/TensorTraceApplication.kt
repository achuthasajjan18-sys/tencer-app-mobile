package com.example

import android.app.Application
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.local.TensorTraceDatabase
import com.example.data.repository.FlashCardRepository
import com.example.data.repository.StreakRepository
import com.example.data.repository.DoubtRepository
import com.example.data.repository.NotesRepository
import com.example.data.repository.RevisionQueueRepository
import com.example.domain.usecase.GetAnimationFramesUseCase
import com.example.domain.usecase.GetFlashCardsUseCase
import com.example.domain.usecase.GetStreakDataUseCase
import com.example.domain.usecase.UpdateStreakUseCase

val Application.dataStore: DataStore<Preferences> by preferencesDataStore(name = "tensortrace_preferences")

class TensorTraceApplication : Application() {
    lateinit var streakRepository: StreakRepository
    lateinit var flashCardRepository: FlashCardRepository
    lateinit var doubtRepository: DoubtRepository
    lateinit var notesRepository: NotesRepository
    lateinit var revisionQueueRepository: RevisionQueueRepository

    lateinit var getStreakDataUseCase: GetStreakDataUseCase
    lateinit var updateStreakUseCase: UpdateStreakUseCase
    lateinit var getFlashCardsUseCase: GetFlashCardsUseCase
    lateinit var getAnimationFramesUseCase: GetAnimationFramesUseCase

    override fun onCreate() {
        super.onCreate()
        val database = TensorTraceDatabase.getDatabase(this)
        streakRepository = StreakRepository(database.streakDao())
        flashCardRepository = FlashCardRepository(database.flashCardProgressDao())
        doubtRepository = DoubtRepository(database.doubtHistoryDao())
        notesRepository = NotesRepository(database.patternNoteDao())
        revisionQueueRepository = RevisionQueueRepository(database.revisionQueueDao())

        getStreakDataUseCase = GetStreakDataUseCase(streakRepository)
        updateStreakUseCase = UpdateStreakUseCase(streakRepository)
        getFlashCardsUseCase = GetFlashCardsUseCase(flashCardRepository)
        getAnimationFramesUseCase = GetAnimationFramesUseCase()
    }
}
