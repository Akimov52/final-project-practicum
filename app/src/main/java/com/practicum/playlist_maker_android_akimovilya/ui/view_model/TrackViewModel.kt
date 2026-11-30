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
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TrackViewModel(
    private val repository: TracksRepository
) : ViewModel() {

    sealed class TrackScreenState {
        object Initial : TrackScreenState()
        object Loading : TrackScreenState()
        data class Content(val track: Track) : TrackScreenState()
    }

    private val _screenState = MutableStateFlow<TrackScreenState>(
        TrackScreenState.Initial
    )
    val screenState: StateFlow<TrackScreenState> = _screenState.asStateFlow()

    fun loadTrack(trackId: Long) {
        viewModelScope.launch {
            _screenState.value = TrackScreenState.Loading

            val track = repository.loadTrackDetail(trackId)

            _screenState.value = TrackScreenState.Content(track)
        }
    }

    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = checkNotNull(this[APPLICATION_KEY]) as MyApplication
                val repository = application.getTracksRepository()

                TrackViewModel(repository)
            }
        }
    }
}
