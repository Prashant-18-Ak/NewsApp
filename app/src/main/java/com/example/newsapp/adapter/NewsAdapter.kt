package com.example.newsapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.newsapp.databinding.ItemNewsBinding
import com.example.newsapp.model.Article
import com.example.newsapp.utils.DateUtils
import android.graphics.drawable.Drawable
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.target.Target

class NewsAdapter(
    private var articles: List<Article>,
    private val onArticleClick: (Article) -> Unit
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    private var showDescription = true
    private var showSource = true
    private var showAuthor = false
    private var showPublishedDate = false

    class NewsViewHolder(
        val binding: ItemNewsBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NewsViewHolder {

        val binding = ItemNewsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: NewsViewHolder,
        position: Int
    ) {
        val article = articles[position]

        Glide.with(holder.itemView.context)
            .clear(holder.binding.ivNewsImage)

        holder.binding.article = article

        holder.binding.tvPublishedDate.text =
            DateUtils.formatPublishedDate(article.publishedAt)

        holder.binding.tvDescription.visibility =
            if (showDescription) View.VISIBLE else View.GONE

        holder.binding.tvSource.visibility =
            if (showSource) View.VISIBLE else View.GONE

        holder.binding.tvAuthor.visibility =
            if (showAuthor) View.VISIBLE else View.GONE

        holder.binding.tvPublishedDate.visibility =
            if (showPublishedDate) View.VISIBLE else View.GONE

        val imageUrl = article.urlToImage

        if (imageUrl.isNullOrBlank()) {

            holder.binding.ivNewsImage.visibility = View.GONE

        } else {

            holder.binding.ivNewsImage.visibility = View.VISIBLE

            Glide.with(holder.itemView.context)
                .load(imageUrl)
                .listener(
                    object : RequestListener<Drawable> {

                        override fun onLoadFailed(
                            e: GlideException?,
                            model: Any?,
                            target: Target<Drawable>,
                            isFirstResource: Boolean
                        ): Boolean {

                            holder.binding.ivNewsImage.visibility = View.GONE

                            return false
                        }

                        override fun onResourceReady(
                            resource: Drawable,
                            model: Any,
                            target: Target<Drawable>?,
                            dataSource: DataSource,
                            isFirstResource: Boolean
                        ): Boolean {

                            holder.binding.ivNewsImage.visibility = View.VISIBLE

                            return false
                        }
                    }
                )
                .into(holder.binding.ivNewsImage)
        }

        holder.binding.root.setOnClickListener {
            onArticleClick(article)
        }

        holder.binding.executePendingBindings()
    }

    override fun getItemCount(): Int {
        return articles.size
    }

    fun updateNews(newArticles: List<Article>) {
        articles = newArticles
        notifyDataSetChanged()
    }

    fun updateDisplaySettings(
        description: Boolean,
        source: Boolean,
        author: Boolean,
        publishedDate: Boolean
    ) {
        showDescription = description
        showSource = source
        showAuthor = author
        showPublishedDate = publishedDate

        notifyDataSetChanged()
    }
}