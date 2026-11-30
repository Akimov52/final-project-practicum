package com.practicum.playlist_maker_android_akimovilya.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.activity.compose.setContent
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import com.practicum.playlist_maker_android_akimovilya.ui.view_model.TrackViewModel

class TrackActivity : ComponentActivity() {

    private val viewModel: TrackViewModel by viewModels {
        TrackViewModel.getViewModelFactory("123")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Text(text = "TrackViewModel: ${viewModel.hashCode()}")
            }
        }
    }
}
