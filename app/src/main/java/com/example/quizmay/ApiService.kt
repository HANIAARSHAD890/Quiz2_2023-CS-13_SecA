package com.example.quizmay


import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("top-headlines")
    fun getTopHeadlines(
        @Query("category") category: String = "general",
        @Query("lang") lang: String = "en",
        @Query("country") country: String?,
        @Query("max") max: Int = 10,
        @Query("apikey") apiKey: String
    ): Call<NewsResponse>
}