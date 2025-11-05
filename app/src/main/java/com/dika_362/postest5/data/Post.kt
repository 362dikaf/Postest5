package com.dika_362.post5.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "post_table")
data class Post(
    val username: String,
    val caption: String,
    val imagePath: String,
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0
)