package com.practicum.playlist_maker_android_akimovilya.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.practicum.playlist_maker_android_akimovilya.MyApplication
import com.practicum.playlist_maker_android_akimovilya.domain.api.TracksRepository
import com.practicum.playlist_maker_android_akimovilya.domain.model.Track
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class Fail(val error: String) : SearchState()
}

class SearchViewModel(
    private val trackRepository: TracksRepository
) : ViewModel() {

    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()

    fun searchTracks(query: String) {
        viewModelScope.launch {
            _searchScreenState.value = SearchState.Searching

            try {
                val result = trackRepository.searchTracksContains(query)

                _searchScreenState.value = if (result.isNotEmpty()) {
                    SearchState.Success(result)
                } else {
                    SearchState.Fail("Ничего не найдено")
                }
            } catch (exception: Exception) {
                _searchScreenState.value = SearchState.Fail(
                    "Ошибка при поиске: ${exception.message ?: "неизвестная ошибка"}"
                )
            }
        }
    }

    fun clearSearch() {
        _searchScreenState.value = SearchState.Initial
    }

    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = checkNotNull(this[APPLICATION_KEY]) as MyApplication
                val repository = application.getTracksRepository()

                SearchViewModel(repository)
            }
        }
    }
}
