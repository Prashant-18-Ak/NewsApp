package com.example.newsapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.model.Article
import com.example.newsapp.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {

    private val repository = NewsRepository()

    private val _articles =
        MutableLiveData<List<Article>>()

    val articles: LiveData<List<Article>>
        get() = _articles

    private val _isLoading =
        MutableLiveData<Boolean>()

    val isLoading: LiveData<Boolean>
        get() = _isLoading

    private val _error =
        MutableLiveData<String?>()

    val error: LiveData<String?>
        get() = _error

    fun fetchNews(forceRefresh: Boolean = false) {

        if (!forceRefresh && !_articles.value.isNullOrEmpty()) {
            return
        }

        _isLoading.value = true

        _error.value = null

        viewModelScope.launch {

            try {

                val response = repository.getNews()

                if (response.isSuccessful) {

                    val newsArticles =
                        response.body()?.articles.orEmpty()

                    _articles.value = newsArticles

                    if (newsArticles.isEmpty()) {
                        _error.value = "No news articles found"
                    }

                } else {

                    _error.value =
                        "Unable to load news. Error: ${response.code()}"
                }

            } catch (e: Exception) {

                _error.value =
                    "Network Error: ${e.message}"

            } finally {

                _isLoading.value = false
            }
        }
    }
}