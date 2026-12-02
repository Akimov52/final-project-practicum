package com.practicum.playlist_maker_android_akimovilya.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import com.google.gson.Gson
import com.practicum.playlist_maker_android_akimovilya.ui.navigation.PlaylistHost
import com.practicum.playlist_maker_android_akimovilya.ui.view_model.SearchViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {

    private val searchViewModel: SearchViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                val navController = rememberNavController()

                PlaylistHost(
                    navController = navController,
                    gson = remember { Gson() },
                    searchViewModel = searchViewModel
                )
            }
        }
    }
}
