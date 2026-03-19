package com.example.myapplication.data.api

import com.example.myapplication.data.model.Post
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPost(): List<Post>
}