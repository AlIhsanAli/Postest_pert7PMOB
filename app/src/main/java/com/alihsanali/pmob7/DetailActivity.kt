package com.alihsanali.pmob7

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.alihsanali.pmob7.databinding.ActivityDetailBinding
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    companion object {
        const val EXTRA_BOOK_TITLE = "extra_book_title"
        const val EXTRA_BOOK_COVER = "extra_book_cover"
        const val EXTRA_BOOK_RELEASE = "extra_book_release"
        const val EXTRA_BOOK_DESCRIPTION = "extra_book_description"
        const val EXTRA_BOOK_PAGES = "extra_book_pages"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra(EXTRA_BOOK_TITLE)
        val cover = intent.getStringExtra(EXTRA_BOOK_COVER)
        val release = intent.getStringExtra(EXTRA_BOOK_RELEASE)
        val description = intent.getStringExtra(EXTRA_BOOK_DESCRIPTION)
        val pages = intent.getIntExtra(EXTRA_BOOK_PAGES, 0)

        binding.txtTitle.text = title
        binding.txtSubtitle.text = title
        binding.txtRelease.text = release
        binding.txtDescription.text = description
        binding.txtPages.text = "Pages: $pages"

        Glide.with(this)
            .load(cover)
            .placeholder(R.drawable.ic_launcher_background)
            .into(binding.imgCover)

        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}