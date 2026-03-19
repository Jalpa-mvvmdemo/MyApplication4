package com.example.myapplication.domain.usecase

import com.example.myapplication.data.model.Post
import com.example.myapplication.data.repository.MainRepository
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(
    private val repository: MainRepository
) {
    //flow of list of post
    suspend operator fun invoke(): List<Post> {
        return repository.getPosts()
    }
}