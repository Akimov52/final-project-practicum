package com.practicum.playlist_maker_android_akimovilya.data.di

import com.practicum.playlist_maker_android_akimovilya.data.NetworkClient
import com.practicum.playlist_maker_android_akimovilya.data.network.RetrofitNetworkClient
import com.practicum.playlist_maker_android_akimovilya.data.network.TracksRepositoryImpl
import com.practicum.playlist_maker_android_akimovilya.domain.api.TracksRepository
import org.koin.dsl.module

val repositoryModule = module {
    factory<NetworkClient> {
        RetrofitNetworkClient()
    }

    factory<TracksRepository> {
        TracksRepositoryImpl(get())
    }
}
