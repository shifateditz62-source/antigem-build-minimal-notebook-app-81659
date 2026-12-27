package com.example.generatedapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.*
import com.example.generatedapp.data.Note
import com.example.generatedapp.ui.NoteViewModel
import com.example.generatedapp.ui.screens.NoteDetailScreen
import com.example.generatedapp.ui.screens.NoteListScreen
import com.example.generatedapp.ui.theme.MinimalNotebookAppTheme

class MainActivity : ComponentActivity() {

    private val noteViewModel: NoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MinimalNotebookAppTheme {
                var currentScreen by remember { mutableStateOf<Screen>(Screen.NoteList) }

                when (val screen = currentScreen) {
                    is Screen.NoteList -> {
                        NoteListScreen(
                            viewModel = noteViewModel,
                            onNoteClick = { note ->
                                currentScreen = Screen.NoteDetail(note)
                            }
                        )
                    }
                    is Screen.NoteDetail -> {
                        NoteDetailScreen(
                            note = screen.note,
                            viewModel = noteViewModel,
                            onBack = {
                                currentScreen = Screen.NoteList
                            }
                        )
                    }
                }
            }
        }
    }
}

sealed class Screen {
    data object NoteList : Screen()
    data class NoteDetail(val note: Note?) : Screen()
}