package com.dika_362.post5

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.dika_362.post5.adapter.PostAdapter
import com.dika_362.post5.adapter.PostActionListener
import com.dika_362.post5.adapter.StoryAdapter
import com.dika_362.post5.data.Post
import com.dika_362.post5.data.PostDatabase
import com.dika_362.post5.data.Story
import com.dika_362.post5.databinding.ActivityMainBinding
import com.dika_362.post5.repository.PostRepository
import com.dika_362.post5.viewmodel.PostViewModel
import com.dika_362.post5.viewmodel.PostViewModelFactory

class MainActivity : AppCompatActivity(), PostActionListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter

    // Deklarasi viewModels dengan Factory
    private val postViewModel: PostViewModel by viewModels {
        val database = PostDatabase.getDatabase(applicationContext)
        val repository = PostRepository(database.postDao())
        PostViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupStoryRecyclerView()
        setupPostRecyclerView()
        setupListeners()

        postViewModel.allPosts.observe(this) { posts ->
            posts?.let {
                postAdapter.submitList(it)
                // Perbaikan: Menggunakan View.VISIBLE dan View.GONE
                if (it.isEmpty()) {
                    binding.tvEmptyState.visibility = View.VISIBLE
                } else {
                    binding.tvEmptyState.visibility = View.GONE
                }
            }
        }
    }

    private fun setupStoryRecyclerView() {
        val storyData = getMockStories()
        storyAdapter = StoryAdapter(storyData)
        binding.rvStories.apply {
            layoutManager = LinearLayoutManager(this@MainActivity, RecyclerView.HORIZONTAL, false)
            adapter = storyAdapter
        }
    }

    private fun setupPostRecyclerView() {
        postAdapter = PostAdapter(this)
        binding.rvPosts.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = postAdapter
        }
    }

    private fun setupListeners() {
        binding.fabAddPost.setOnClickListener {
            val intent = Intent(this, AddEditPostActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onEdit(post: Post) {
        val intent = Intent(this, AddEditPostActivity::class.java).apply {
            putExtra(AddEditPostActivity.EXTRA_POST_ID, post.id)
            putExtra(AddEditPostActivity.EXTRA_USERNAME, post.username)
            putExtra(AddEditPostActivity.EXTRA_CAPTION, post.caption)
            putExtra(AddEditPostActivity.EXTRA_IMAGE_PATH, post.imagePath)
        }
        startActivity(intent)
    }

    override fun onDelete(post: Post) {
        postViewModel.delete(post)
        Toast.makeText(this, "Postingan ${post.username} telah dihapus", Toast.LENGTH_SHORT).show()
    }

    private fun getMockStories(): List<Story> {
        return listOf(
            // Asumsi R.drawable.ic_person ada.
            Story("Anda", R.drawable.ic_person.toString(), false),
            Story("Budi", R.drawable.ic_person.toString(), false),
            Story("Cici", R.drawable.ic_person.toString(), true),
            Story("Dede", R.drawable.ic_person.toString(), false),
            Story("Euis", R.drawable.ic_person.toString(), true),
            Story("Faisal", R.drawable.ic_person.toString(), false),
            Story("Gita", R.drawable.ic_person.toString(), true),
        )
    }
}