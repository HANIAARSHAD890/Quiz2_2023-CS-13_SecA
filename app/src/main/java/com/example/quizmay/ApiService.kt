package com.example.quizmay

import android.telecom.Call
import androidx.room.Query

interface ApiService {

    @GET("top-headlines")
    fun getTopHeadlines(
        @Query("category") category: String = "general",
        @Query("lang") lang: String = "en",
        @Query("country") country: String,
        @Query("max") max: Int = 10,
        @Query("apikey") apiKey: String
    ): Call<NewsResponse>
}