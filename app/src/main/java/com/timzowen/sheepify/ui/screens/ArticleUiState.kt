package com.timzowen.sheepify.ui.screens

import com.timzowen.sheepify.data.Article

sealed interface ArticleUiState {
    object Loading : ArticleUiState
    data class Success(val data: List<Article>) : ArticleUiState
    data class Error(val message: String) : ArticleUiState
}
