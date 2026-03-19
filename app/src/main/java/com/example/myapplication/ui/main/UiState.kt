package com.example.myapplication.ui.main

import com.example.myapplication.data.model.Post

sealed class UiState {
    data object Loading : UiState()
//    data class Success(val data: Post) : UiState()
    data class Success(val data: List<Post>) : UiState()
    data class Error(val message: String) : UiState()
}