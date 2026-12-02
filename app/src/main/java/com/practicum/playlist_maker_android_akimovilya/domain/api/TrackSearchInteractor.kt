package com.practicum.playlist_maker_android_akimovilya.domain.api

import com.practicum.playlist_maker_android_akimovilya.domain.model.Track

interface TrackSearchInteractor {
    fun searchTracks(expression: String): List<Track>
    suspend fun loadSomeData(): List<Track>
}
