package com.example.newsapp.data.remote

import com.example.newsapp.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {

//    https://newsapi.org/v2/top-headlines?country=us&apiKey=5e7c95cfb25c4095886b58fd7db11de2

    @GET("top-headlines")
    suspend fun getBreakingNews(
        @Query("category") category: String,
        @Query("country") country : String = "us",
        @Query("apiKey") apiKey:String = API_KEY
    ): NewsResponse

    @GET("everything")
    suspend fun searchForNews(
        @Query("q") query: String,
        @Query("apiKey") apiKey:String = API_KEY
    ): NewsResponse

    companion object{
        const val BASE_URL = "https://newsapi.org/v2/"
        const val API_KEY = "5e7c95cfb25c4095886b58fd7db11de2"
    }
}