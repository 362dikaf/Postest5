package com.dika_362.post5.adapter

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.dika_362.post5.R
import com.dika_362.post5.data.Story
import com.dika_362.post5.databinding.ItemStoryBinding
import de.hdodenhof.circleimageview.CircleImageView

class StoryAdapter(private val stories: List<Story>) :
    RecyclerView.Adapter<StoryAdapter.StoryViewHolder>() {

    inner class StoryViewHolder(private val binding: ItemStoryBinding, private val context: Context) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(story: Story) {
            binding.tvStoryUsername.text = story.username

            val imageDrawable: Drawable? = try {
                val imageResId = story.imagePath.toInt()
                ContextCompat.getDrawable(context, imageResId)
            } catch (e: Exception) {
                ContextCompat.getDrawable(context, R.drawable.ic_person)
            }

            binding.ivStoryProfile.setImageDrawable(imageDrawable)

            setStoryBorder(binding.ivStoryProfile, story.isViewed)
        }

        private fun setStoryBorder(imageView: CircleImageView, isViewed: Boolean) {
            if (isViewed) {
                imageView.borderColor = ContextCompat.getColor(context, R.color.gray_light)
                imageView.borderWidth = 2
            } else {
                imageView.borderColor = ContextCompat.getColor(context, R.color.story_ring)
                imageView.borderWidth = 4
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val binding = ItemStoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StoryViewHolder(binding, parent.context)
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        holder.bind(stories[position])
    }

    override fun getItemCount(): Int = stories.size
}