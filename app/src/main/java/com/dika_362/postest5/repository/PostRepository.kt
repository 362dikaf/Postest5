package com.dika_362.post5.repository

import com.dika_362.post5.data.Post
import com.dika_362.post5.data.PostDao
import kotlinx.coroutines.flow.Flow

class PostRepository(private val postDao: PostDao) {

    val allPosts: Flow<List<Post>> = postDao.getAllPosts()

    suspend fun getPostById(postId: Int): Post? {
        return postDao.getPostById(postId)
    }

    suspend fun insert(post: Post): Long {
        return postDao.insert(post)
    }

    suspend fun update(post: Post) {
        postDao.update(post)
    }

    suspend fun delete(post: Post) {
        postDao.delete(post)
    }
}