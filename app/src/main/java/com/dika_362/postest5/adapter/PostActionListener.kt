package com.dika_362.post5.adapter

import com.dika_362.post5.data.Post

interface PostActionListener {
    fun onEdit(post: Post)
    fun onDelete(post: Post)
}