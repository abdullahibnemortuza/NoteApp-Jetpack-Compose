package com.mortuzamizan.noteapp.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.mortuzamizan.noteapp.model.Note
import com.mortuzamizan.noteapp.viewmodel.NoteViewModel

@Composable
fun AddEditNoteScreen(
    viewModel: NoteViewModel,
    note: Note?,
    onSave: () -> Unit
) {
    var title by remember { mutableStateOf(note?.title ?: "") }
    var description by remember { mutableStateOf(note?.description ?: "") }
    val context = LocalContext.current

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        )

        Button(
            onClick = {
                if (title.isEmpty() || description.isEmpty()) {
                    Toast.makeText(context, "All field requires.", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (note == null) viewModel.addNote(title, description)
                else viewModel.update(note.copy(title = title, description = description))
                onSave()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Note")
        }
    }
}