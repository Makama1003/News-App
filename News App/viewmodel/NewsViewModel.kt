package com.example.newsapp.viewmodel

import androidx.lifecycle.*
import com.example.newsapp.model.Article
import com.example.newsapp.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {

    private val repository = NewsRepository()

    private val _newsList = MutableLiveData<List<Article>>()
    val newsList: LiveData<List<Article>> = _newsList

    fun fetchNews(category: String) {

        viewModelScope.launch {

            val response = repository.getNews(
                category,
                "9ddaf4434ee94578a021aa92acddbfd4"
            )

            if (response.isSuccessful) {
                _newsList.postValue(response.body()?.articles)
            }
        }
    }
}