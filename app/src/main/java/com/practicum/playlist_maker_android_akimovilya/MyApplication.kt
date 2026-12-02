package com.practicum.playlist_maker_android_akimovilya

import android.app.Application
import com.practicum.playlist_maker_android_akimovilya.data.di.repositoryModule
import com.practicum.playlist_maker_android_akimovilya.ui.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MyApplication)
            modules(
                repositoryModule,
                viewModelModule
            )
        }
    }
}
