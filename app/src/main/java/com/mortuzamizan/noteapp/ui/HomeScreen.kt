package com.mortuzamizan.noteapp.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mortuzamizan.noteapp.model.Note
import com.mortuzamizan.noteapp.viewmodel.NoteViewModel

@Composable
fun HomeScreen(
    viewModel: NoteViewModel,
    onAddNote: () -> Unit,
    onEditNote: (Note) -> Unit
) {
    val notes by viewModel.notes.collectAsState()
    var query by remember { mutableStateOf("") }

    Scaffold (modifier = Modifier.fillMaxSize()) {innerPadding ->
        Box(Modifier.fillMaxSize().padding(innerPadding)) { //

            Column(Modifier.fillMaxSize().padding(12.dp)) {

                // ---- Search Bar ----
                OutlinedTextField(
                    value = query,
                    onValueChange = {
                        query = it
                        viewModel.setSearchQuery(it)
                    },
                    placeholder = { Text("Search notes...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                // ---- Notes List ----
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 90.dp) //
                ) {
                    items(notes.size) { i ->
                        val note = notes[i]
                        NoteItem(
                            note = note,
                            onClick = { onEditNote(note) },
                            onDelete = { viewModel.delete(note) },
                            onFavorite = { viewModel.toggleFavorite(note) }
                        )
                    }
                }
            }

            // ---- Floating Action Button ----
            FloatingActionButton(
                onClick = onAddNote,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Note")
            }
        }
    }


}