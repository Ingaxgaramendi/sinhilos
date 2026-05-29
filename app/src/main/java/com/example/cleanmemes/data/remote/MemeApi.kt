package com.example.cleanmemes.data.remote

import retrofit2.http.GET

interface MemeApi {
    @GET("gimme")
    suspend fun getRandomMeme(): MemeResponse
}
