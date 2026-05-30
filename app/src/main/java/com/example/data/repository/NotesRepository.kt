package com.example.data.repository

import com.example.data.local.dao.PatternNoteDao
import com.example.data.local.entity.PatternNote
import kotlinx.coroutines.flow.Flow

class NotesRepository(private val patternNoteDao: PatternNoteDao) {
    val allNotes: Flow<List<PatternNote>> = patternNoteDao.getAllNotes()

    fun getNoteByPatternFlow(patternId: String): Flow<PatternNote?> {
        return patternNoteDao.getNoteByPatternFlow(patternId)
    }

    suspend fun getNoteByPattern(patternId: String): PatternNote? {
        return patternNoteDao.getNoteByPattern(patternId)
    }

    suspend fun saveNote(patternId: String, patternName: String, content: String) {
        val existing = patternNoteDao.getNoteByPattern(patternId)
        val note = if (existing != null) {
            existing.copy(content = content, updatedAt = System.currentTimeMillis())
        } else {
            PatternNote(patternId = patternId, patternName = patternName, content = content)
        }
        patternNoteDao.insert(note)
    }

    suspend fun deleteNoteById(id: String) {
        patternNoteDao.deleteById(id)
    }
}
