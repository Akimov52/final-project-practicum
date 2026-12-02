package com.practicum.playlist_maker_android_akimovilya.ui.di

import com.practicum.playlist_maker_android_akimovilya.ui.view_model.SearchViewModel
import com.practicum.playlist_maker_android_akimovilya.ui.view_model.TrackViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel {
        SearchViewModel(get())
    }

    viewModel {
        TrackViewModel(get())
    }
}
