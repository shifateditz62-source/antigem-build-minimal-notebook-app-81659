package com.example.generatedapp.data

import kotlinx.coroutines.flow.Flow

class NoteRepository(private val noteDao: NoteDao) {

    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()
    val allCategories: Flow<List<String>> = noteDao.getAllCategories()

    fun searchNotes(query: String): Flow<List<Note>> {
        return if (query.isBlank()) {
            allNotes
        } else {
            noteDao.searchNotes(query)
        }
    }

    fun getNotesByCategory(category: String): Flow<List<Note>> {
        return noteDao.getNotesByCategory(category)
    }

    suspend fun insertNote(note: Note) {
        noteDao.insertNote(note)
    }

    suspend fun updateNote(note: Note) {
        noteDao.updateNote(note)
    }

    suspend fun deleteNote(note: Note) {
        noteDao.deleteNote(note)
    }
}