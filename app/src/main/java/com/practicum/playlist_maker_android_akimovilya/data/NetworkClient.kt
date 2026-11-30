package com.practicum.playlist_maker_android_akimovilya.data

import com.practicum.playlist_maker_android_akimovilya.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}
