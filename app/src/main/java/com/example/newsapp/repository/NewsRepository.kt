package com.example.newsapp.repository

import com.example.newsapp.model.NewsResponse
import com.example.newsapp.network.RetrofitClient
import retrofit2.Response

class NewsRepository {

    suspend fun getNews(): Response<NewsResponse> {
        return RetrofitClient.apiService.getNews()
    }
}