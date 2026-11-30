package com.practicum.playlist_maker_android_akimovilya.data.network

import com.practicum.playlist_maker_android_akimovilya.data.NetworkClient
import com.practicum.playlist_maker_android_akimovilya.data.dto.TrackSearchResponse
import com.practicum.playlist_maker_android_akimovilya.data.dto.TracksSearchRequest
import com.practicum.playlist_maker_android_akimovilya.domain.api.TracksRepository
import com.practicum.playlist_maker_android_akimovilya.domain.model.Track
import kotlinx.coroutines.delay
import java.util.Locale

class TracksRepositoryImpl(
    private val networkClient: NetworkClient
) : TracksRepository {

    override fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))

        if (response.resultCode == 200) {
            return (response as TrackSearchResponse).results.map { trackDto ->
                val seconds = trackDto.trackTimeMillis / 1000
                val minutes = seconds / 60
                val trackTime = String.format(
                    Locale.getDefault(),
                    "%02d:%02d",
                    minutes,
                    seconds % 60
                )

                Track(
                    id = trackDto.id,
                    trackName = trackDto.trackName,
                    artistName = trackDto.artistName,
                    trackTime = trackTime
                )
            }
        }

        return emptyList()
    }

    override suspend fun loadSomeData(): List<Track> {
        delay(5000L)
        return emptyList()
    }

    override suspend fun loadTrackDetail(trackId: Long): Track {
        delay(3000L)

        return Track(
            id = trackId,
            trackName = "Test Track",
            artistName = "Test Artist",
            trackTime = "3:45"
        )
    }
}
