package com.example.generatedapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.generatedapp.data.Note
import com.example.generatedapp.data.NoteDatabase
import com.example.generatedapp.data.NoteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NoteRepository

    val allNotes: StateFlow<List<Note>>

    init {
        val noteDao = NoteDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(noteDao)
        allNotes = repository.allNotes.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun addNote(title: String, content: String, category: String, isPinned: Boolean = false) {
        viewModelScope.launch {
            val note = Note(
                title = title.ifBlank { "Untitled Note" },
                content = content,
                category = category.ifBlank { "General" },
                isPinned = isPinned
            )
            repository.insertNote(note)
        }
    }

    fun updateNote(note: Note, title: String, content: String, category: String, isPinned: Boolean) {
        viewModelScope.launch {
            val updated = note.copy(
                title = title.ifBlank { "Untitled Note" },
                content = content,
                category = category.ifBlank { "General" },
                isPinned = isPinned,
                timestamp = System.currentTimeMillis()
            )
            repository.updateNote(updated)
        }
    }

    fun togglePin(note: Note) {
        viewModelScope.launch {
            val updated = note.copy(isPinned = !note.isPinned)
            repository.updateNote(updated)
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }
}