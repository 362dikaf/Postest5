package com.dika_362.post5.adapter

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.dika_362.post5.R
import com.dika_362.post5.data.Post
import com.dika_362.post5.databinding.ItemPostBinding

class PostAdapter(private val listener: PostActionListener) :
    ListAdapter<Post, PostAdapter.PostViewHolder>(PostDiffCallback()) {

    inner class PostViewHolder(private val binding: ItemPostBinding, private val context: Context) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(post: Post) {
            binding.tvUsername.text = post.username

            binding.tvUsernameCaption.text = post.username
            binding.tvCaption.text = post.caption

            val imageDrawable: Drawable? = try {
                val imageResId = post.imagePath.toInt()
                ContextCompat.getDrawable(context, imageResId)
            } catch (e: Exception) {
                ContextCompat.getDrawable(context, R.drawable.ic_image_placeholder)
            }
            binding.ivPostImage.setImageDrawable(imageDrawable)

            binding.btnMore.setOnClickListener {
                showPopupMenu(it, post)
            }
        }

        private fun showPopupMenu(view: android.view.View, post: Post) {
            val popup = PopupMenu(view.context, view)
            popup.menuInflater.inflate(R.menu.post_menu, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_edit -> {
                        listener.onEdit(post)
                        true
                    }
                    R.id.action_delete -> {
                        listener.onDelete(post)
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding, parent.context)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}