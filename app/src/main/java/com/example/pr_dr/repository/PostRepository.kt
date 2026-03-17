package com.example.pr_dr.repository

import androidx.lifecycle.LiveData
import com.example.pr_dr.dto.Post

interface PostRepository {
    fun getAll(): LiveData<List<Post>>
    fun likeById(id: Long)
    fun shareById(id: Long)
    fun increaseViews(id: Long)
}
