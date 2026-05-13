package com.example.newsapp.ui

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.newsapp.databinding.ItemNewsBinding
import com.example.newsapp.model.Article

class NewsAdapter(
    private var newsList: List<Article>
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    inner class NewsViewHolder(val binding: ItemNewsBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {

        val binding = ItemNewsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {

        val article = newsList[position]

        holder.binding.newsTitle.text = article.title
        holder.binding.newsDescription.text = article.description

        Glide.with(holder.itemView.context)
            .load(article.urlToImage)
            .into(holder.binding.newsImage)

        holder.itemView.setOnClickListener {

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(article.url)
            )

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = newsList.size

    fun updateNews(newList: List<Article>) {
        newsList = newList
        notifyDataSetChanged()
    }
}