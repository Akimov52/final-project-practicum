package com.practicum.playlist_maker_android_akimovilya.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.practicum.playlist_maker_android_akimovilya.MyApplication
import com.practicum.playlist_maker_android_akimovilya.domain.api.TrackSearchInteractor
import com.practicum.playlist_maker_android_akimovilya.domain.model.Track
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TrackViewModel(
    private val tracksInteractor: TrackSearchInteractor
) : ViewModel() {

    private val _loadingStateFlow = MutableStateFlow(true)

    fun getLoadingStateFlow(): StateFlow<Boolean> = _loadingStateFlow.asStateFlow()

    init {
        viewModelScope.launch {
            val data: List<Track> = tracksInteractor.loadSomeData()
            _loadingStateFlow.value = false
        }
    }

    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = checkNotNull(this[APPLICATION_KEY]) as MyApplication
                val interactor = application.provideTrackSearchInteractor()

                TrackViewModel(interactor)
            }
        }
    }
}
