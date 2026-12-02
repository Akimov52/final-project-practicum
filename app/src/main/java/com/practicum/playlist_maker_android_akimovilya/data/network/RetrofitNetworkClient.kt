package com.practicum.playlist_maker_android_akimovilya.data.network

import com.practicum.playlist_maker_android_akimovilya.data.NetworkClient
import com.practicum.playlist_maker_android_akimovilya.data.dto.BaseResponse
import com.practicum.playlist_maker_android_akimovilya.data.dto.TrackSearchResponse

class RetrofitNetworkClient : NetworkClient {

    override fun doRequest(dto: Any): BaseResponse {
        // Временная заглушка. Реальный сетевой запрос будет добавлен позже.
        return TrackSearchResponse(emptyList())
    }
}
