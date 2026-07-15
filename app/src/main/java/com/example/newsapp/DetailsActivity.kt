package com.example.newsapp

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.newsapp.databinding.ActivityDetailsBinding
import com.example.newsapp.model.Article
import com.example.newsapp.utils.DateUtils
import com.example.newsapp.utils.TextUtils
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSystemBars()

        val article = getArticleFromIntent()

        if (article == null) {
            finish()
            return
        }

        binding.article = article

        binding.tvPublishedAt.text =
            DateUtils.formatPublishedDate(article.publishedAt)

        binding.tvDetailsContent.text =
            TextUtils.cleanArticleText(article.content)

        Glide.with(this)
            .load(article.urlToImage)
            .into(binding.ivDetailsImage)

        binding.toolbarDetails.setNavigationOnClickListener {
            finish()
        }

        binding.btnReadFullArticle.setOnClickListener {

            val articleUrl = article.url

            if (!articleUrl.isNullOrBlank()) {

                val browserIntent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(articleUrl)
                )

                startActivity(browserIntent)
            }
        }
    }

    private fun setupSystemBars() {

        ViewCompat.setOnApplyWindowInsetsListener(binding.toolbarDetails) { view, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                view.paddingLeft,
                systemBars.top,
                view.paddingRight,
                view.paddingBottom
            )

            insets
        }
    }

    @Suppress("DEPRECATION")
    private fun getArticleFromIntent(): Article? {

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            intent.getSerializableExtra(
                EXTRA_ARTICLE,
                Article::class.java
            )

        } else {

            intent.getSerializableExtra(EXTRA_ARTICLE) as? Article
        }
    }

    companion object {
        const val EXTRA_ARTICLE = "extra_article"
    }
}