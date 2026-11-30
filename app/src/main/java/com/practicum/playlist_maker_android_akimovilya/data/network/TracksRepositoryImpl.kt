package com.practicum.playlist_maker_android_akimovilya.data.network

import com.practicum.playlist_maker_android_akimovilya.data.NetworkClient
import com.practicum.playlist_maker_android_akimovilya.data.dto.TrackDto
import com.practicum.playlist_maker_android_akimovilya.data.dto.TrackSearchResponse
import com.practicum.playlist_maker_android_akimovilya.data.dto.TracksSearchRequest
import com.practicum.playlist_maker_android_akimovilya.domain.api.TracksRepository
import com.practicum.playlist_maker_android_akimovilya.domain.model.Track
import kotlinx.coroutines.delay
import java.util.Locale

class TracksRepositoryImpl(
    private val networkClient: NetworkClient
) : TracksRepository {

    private val tracksDto = listOf(
        TrackDto(1, "Yesterday (Remastered 2009)", "The Beatles", 125000L),
        TrackDto(2, "Here Comes The Sun (Remastered...)", "The Beatles", 187000L),
        TrackDto(3, "No Reply", "The Beatles", 152000L),
        TrackDto(4, "Let It Be", "The Beatles", 243000L),
        TrackDto(5, "Girl", "The Beatles", 138000L),
        TrackDto(6, "Michelle", "The Beatles", 167000L),
        TrackDto(7, "Eleanor Rigby", "The Beatles", 198000L),
        TrackDto(8, "Come Together", "The Beatles", 259000L)
    )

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

    override suspend fun searchTracksContains(expression: String): List<Track> {
        delay(3000L)

        return tracksDto
            .filter { track ->
                track.trackName.contains(expression, ignoreCase = true) ||
                    track.artistName.contains(expression, ignoreCase = true)
            }
            .map { trackDto ->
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
}
