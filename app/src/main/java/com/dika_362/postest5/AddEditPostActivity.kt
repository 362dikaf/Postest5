package com.dika_362.post5

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.dika_362.post5.data.Post
import com.dika_362.post5.data.PostDatabase
import com.dika_362.post5.databinding.ActivityAddEditPostBinding
import com.dika_362.post5.repository.PostRepository
import com.dika_362.post5.viewmodel.PostViewModel
import com.dika_362.post5.viewmodel.PostViewModelFactory
import kotlinx.coroutines.launch

class AddEditPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditPostBinding

    private var postId: Int = -1
    private var isEditMode: Boolean = false

    private val postViewModel: PostViewModel by viewModels {
        val database = PostDatabase.getDatabase(applicationContext)
        val repository = PostRepository(database.postDao())
        PostViewModelFactory(repository)
    }

    companion object {
        const val EXTRA_POST_ID = "extra_post_id"
        const val EXTRA_USERNAME = "extra_username"
        const val EXTRA_CAPTION = "extra_caption"
        const val EXTRA_IMAGE_PATH = "extra_image_path"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        loadIntentData()
        setupListeners()
    }

    private fun setupToolbar() {
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = if (isEditMode) "Edit Post" else "Tambah Post Baru"
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun loadIntentData() {
        // Variabel member kelas digunakan di sini
        postId = intent.getIntExtra(EXTRA_POST_ID, -1)
        isEditMode = postId != -1

        if (isEditMode) {
            binding.etUsername.setText(intent.getStringExtra(EXTRA_USERNAME))
            binding.etCaption.setText(intent.getStringExtra(EXTRA_CAPTION))
        }
    }

    private fun setupListeners() {
        binding.btnSave.setOnClickListener {
            savePost()
        }

        binding.btnSelectImage.setOnClickListener {
            Toast.makeText(this, "Fitur pilih gambar belum diimplementasikan", Toast.LENGTH_SHORT).show()
        }
    }

    private fun savePost() {
        val username = binding.etUsername.text.toString().trim()
        val caption = binding.etCaption.text.toString().trim()

        val imagePath = R.drawable.ic_image_placeholder.toString()

        if (username.isEmpty() || caption.isEmpty()) {
            Toast.makeText(this, "Isi semua kolom dulu", Toast.LENGTH_SHORT).show()
            return
        }

        val post = if (isEditMode) {
            Post(
                id = postId,
                username = username,
                caption = caption,
                imagePath = intent.getStringExtra(EXTRA_IMAGE_PATH) ?: imagePath
            )
        } else {
            Post(
                username = username,
                caption = caption,
                imagePath = imagePath
            )
        }

        lifecycleScope.launch {
            if (isEditMode) {
                postViewModel.update(post)
                Toast.makeText(this@AddEditPostActivity, "Postingan diperbarui", Toast.LENGTH_SHORT).show()
            } else {
                postViewModel.insert(post)
                Toast.makeText(this@AddEditPostActivity, "Postingan baru ditambahkan", Toast.LENGTH_SHORT).show()
            }
            finish()
        }
    }
}