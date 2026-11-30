package com.practicum.playlist_maker_android_akimovilya

import android.app.Application
import com.practicum.playlist_maker_android_akimovilya.data.network.RetrofitNetworkClient
import com.practicum.playlist_maker_android_akimovilya.data.network.TracksRepositoryImpl
import com.practicum.playlist_maker_android_akimovilya.domain.api.TrackSearchInteractor
import com.practicum.playlist_maker_android_akimovilya.domain.api.TracksRepository
import com.practicum.playlist_maker_android_akimovilya.domain.impl.TrackSearchInteractorImpl

class MyApplication : Application() {

    private fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient())
    }

    fun provideTrackSearchInteractor(): TrackSearchInteractor {
        return TrackSearchInteractorImpl(getTracksRepository())
    }
}
