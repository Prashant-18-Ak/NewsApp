package com.example.newsapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.CheckBox
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.newsapp.adapter.NewsAdapter
import com.example.newsapp.databinding.ActivityMainBinding
import com.example.newsapp.model.Article
import com.example.newsapp.viewmodel.NewsViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var newsAdapter: NewsAdapter

    private lateinit var viewModel: NewsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        setupSystemBars()

        setupRecyclerView()

        setupViewModel()

        observeViewModel()

        loadDisplaySettings()

        setupCustomizationMenu()

        setupRetryButton()

        setupSwipeRefresh()

        viewModel.fetchNews()
    }

    private fun setupSystemBars() {

        ViewCompat.setOnApplyWindowInsetsListener(binding.toolbar) { view, insets ->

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

    private fun setupRetryButton() {

        binding.btnRetry.setOnClickListener {

            viewModel.fetchNews(forceRefresh = true)
        }
    }

    private fun setupSwipeRefresh() {

        binding.swipeRefreshLayout.setOnRefreshListener {

            viewModel.fetchNews(forceRefresh = true)
        }
    }


    // --------------------------------------------------
    // RecyclerView Setup
    // --------------------------------------------------

    private fun setupRecyclerView() {

        newsAdapter = NewsAdapter(emptyList()) { article ->

            openDetailsScreen(article)
        }

        binding.recyclerViewNews.apply {

            layoutManager =
                LinearLayoutManager(this@MainActivity)

            adapter = newsAdapter
        }
    }


    // --------------------------------------------------
    // ViewModel Setup
    // --------------------------------------------------

    private fun setupViewModel() {

        viewModel = ViewModelProvider(this)[NewsViewModel::class.java]
    }


    // --------------------------------------------------
    // Observe LiveData
    // --------------------------------------------------

    private fun observeViewModel() {

        // Observe Articles
        viewModel.articles.observe(this) { articles ->

            newsAdapter.updateNews(articles)
        }


        // Observe Loading State
        viewModel.isLoading.observe(this) { isLoading ->

            binding.progressBar.visibility =
                if (isLoading && !binding.swipeRefreshLayout.isRefreshing) {
                    View.VISIBLE
                } else {
                    View.GONE
                }

            if (!isLoading) {
                binding.swipeRefreshLayout.isRefreshing = false
            }
        }


        // Observe Errors
        viewModel.error.observe(this) { errorMessage ->

            if (errorMessage.isNullOrBlank()) {

                binding.tvError.visibility = View.GONE
                binding.btnRetry.visibility = View.GONE

            } else {

                binding.tvError.text = errorMessage
                binding.tvError.visibility = View.VISIBLE
                binding.btnRetry.visibility = View.VISIBLE
            }
        }
    }


    // --------------------------------------------------
    // Open Details Screen
    // --------------------------------------------------

    private fun openDetailsScreen(article: Article) {

        val intent = Intent(
            this,
            DetailsActivity::class.java
        )

        intent.putExtra(
            DetailsActivity.EXTRA_ARTICLE,
            article
        )

        startActivity(intent)
    }


    // --------------------------------------------------
    // Toolbar Settings Menu
    // --------------------------------------------------

    private fun setupCustomizationMenu() {

        binding.toolbar.setOnMenuItemClickListener { menuItem ->

            when (menuItem.itemId) {

                R.id.action_customize -> {

                    showCustomizationDialog()

                    true
                }

                else -> false
            }
        }
    }


    // --------------------------------------------------
    // Customization Dialog
    // --------------------------------------------------

    private fun showCustomizationDialog() {

        val dialogView = LayoutInflater.from(this)
            .inflate(
                R.layout.dialog_customization,
                null
            )


        val checkDescription =
            dialogView.findViewById<CheckBox>(
                R.id.checkDescription
            )

        val checkSource =
            dialogView.findViewById<CheckBox>(
                R.id.checkSource
            )

        val checkAuthor =
            dialogView.findViewById<CheckBox>(
                R.id.checkAuthor
            )

        val checkPublishedDate =
            dialogView.findViewById<CheckBox>(
                R.id.checkPublishedDate
            )


        val preferences =
            getSharedPreferences(
                PREFS_NAME,
                Context.MODE_PRIVATE
            )


        // Load existing preferences

        checkDescription.isChecked =
            preferences.getBoolean(
                "show_description",
                true
            )

        checkSource.isChecked =
            preferences.getBoolean(
                "show_source",
                true
            )

        checkAuthor.isChecked =
            preferences.getBoolean(
                "show_author",
                false
            )

        checkPublishedDate.isChecked =
            preferences.getBoolean(
                "show_published_date",
                false
            )


        MaterialAlertDialogBuilder(this)

            .setTitle("Customize Home Screen")

            .setView(dialogView)

            .setPositiveButton("Save") { _, _ ->


                // Save preferences

                preferences.edit()

                    .putBoolean(
                        "show_description",
                        checkDescription.isChecked
                    )

                    .putBoolean(
                        "show_source",
                        checkSource.isChecked
                    )

                    .putBoolean(
                        "show_author",
                        checkAuthor.isChecked
                    )

                    .putBoolean(
                        "show_published_date",
                        checkPublishedDate.isChecked
                    )

                    .apply()


                // Update RecyclerView immediately

                newsAdapter.updateDisplaySettings(

                    checkDescription.isChecked,

                    checkSource.isChecked,

                    checkAuthor.isChecked,

                    checkPublishedDate.isChecked
                )
            }

            .setNegativeButton(
                "Cancel",
                null
            )

            .show()
    }


    // --------------------------------------------------
    // Load Saved Preferences
    // --------------------------------------------------

    private fun loadDisplaySettings() {

        val preferences =
            getSharedPreferences(
                PREFS_NAME,
                Context.MODE_PRIVATE
            )


        val showDescription =
            preferences.getBoolean(
                "show_description",
                true
            )

        val showSource =
            preferences.getBoolean(
                "show_source",
                true
            )

        val showAuthor =
            preferences.getBoolean(
                "show_author",
                false
            )

        val showPublishedDate =
            preferences.getBoolean(
                "show_published_date",
                false
            )


        newsAdapter.updateDisplaySettings(

            showDescription,

            showSource,

            showAuthor,

            showPublishedDate
        )
    }


    companion object {

        private const val PREFS_NAME =
            "news_preferences"
    }
}