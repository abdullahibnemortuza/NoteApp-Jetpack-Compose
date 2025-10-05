package com.mortuzamizan.noteapp.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.room.Room
import com.mortuzamizan.noteapp.model.NoteDatabase
import com.mortuzamizan.noteapp.repository.NoteRepository
import com.mortuzamizan.noteapp.ui.theme.NoteAppTheme
import com.mortuzamizan.noteapp.viewmodel.NoteViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Room & Repo manually
        val db = Room.databaseBuilder(
            applicationContext,
            NoteDatabase::class.java,
            "note_db"
        ).build()
        val repo = NoteRepository(db.noteDao())
        val viewModel = NoteViewModel(repo)

        setContent {
            val navController = rememberNavController()

            NavHost(navController, startDestination = "home") {

                // ---- Home Screen ----
                composable("home") {
                    HomeScreen(
                        viewModel = viewModel,
                        onAddNote = { navController.navigate("add") },
                        onEditNote = { note ->
                            navController.navigate("edit/${note.id}")
                        }
                    )
                }

                // ---- Add Screen ----
                composable("add") {
                    AddEditNoteScreen(viewModel, note = null) {
                        navController.popBackStack()
                    }
                }

                // ---- Edit Screen ----
                composable(
                    route = "edit/{noteId}",
                    arguments = listOf(navArgument("noteId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val noteId = backStackEntry.arguments?.getInt("noteId")
                    val note = viewModel.notes.collectAsState().value.find { it.id == noteId }

                    AddEditNoteScreen(viewModel, note = note) {
                        navController.popBackStack()
                    }
                }
            }
        }
    }
}