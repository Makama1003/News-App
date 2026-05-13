package com.example.newsapp.repository

import com.example.newsapp.api.RetrofitInstance

class NewsRepository {

    suspend fun getNews(category: String, apiKey: String) =
        RetrofitInstance.api.getTopHeadlines(
            category = category,
            apiKey = apiKey
        )
}