package com.mortuzamizan.noteapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mortuzamizan.noteapp.model.Note
import com.mortuzamizan.noteapp.repository.NoteRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NoteViewModel(private val repo: NoteRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val notes = searchQuery.flatMapLatest { query ->
        if (query.isEmpty()) repo.getAllNotes() else repo.searchNotes(query)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun addNote(title: String, desc: String) = viewModelScope.launch {
        repo.insert(Note(title = title, description = desc))
    }

    fun update(note: Note) = viewModelScope.launch {
        repo.update(note)
    }

    fun delete(note: Note) = viewModelScope.launch {
        repo.delete(note)
    }

    fun toggleFavorite(note: Note) = viewModelScope.launch {
        repo.update(note.copy(isFavorite = !note.isFavorite))
    }
}