package com.example.quizmay

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class NewsAdapter(
    private val context: Context,
    private val newsList: List<NewsModel>
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    class NewsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageNews: ImageView = itemView.findViewById(R.id.imageNews)
        val textTitle: TextView = itemView.findViewById(R.id.textTitle)
        val textSource: TextView = itemView.findViewById(R.id.textSource)
        val textDate: TextView = itemView.findViewById(R.id.textDate)
        val cardNews: CardView = itemView.findViewById(R.id.cardNews)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_news, parent, false)
        return NewsViewHolder(view)
    }

    override fun getItemCount(): Int = newsList.size

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val news = newsList[position]

        holder.textTitle.text = news.title ?: "No Title"
        holder.textSource.text = news.source?.name ?: "Unknown Source"
        holder.textDate.text = news.publishedAt ?: ""

        Glide.with(context)
            .load(news.image)
            .placeholder(R.drawable.default_img)
            .error(R.drawable.default_img)
            .into(holder.imageNews)

        // Helper function to open details
        val openDetail = {
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra("news", news)
            context.startActivity(intent)
        }

        // Set click listener on the Card and the Image specifically
        holder.cardNews.setOnClickListener { openDetail() }
        holder.imageNews.setOnClickListener { openDetail() }
    }
}
