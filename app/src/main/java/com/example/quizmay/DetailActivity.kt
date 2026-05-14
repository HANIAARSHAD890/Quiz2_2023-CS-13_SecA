package com.example.quizmay

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val imageNews = findViewById<ImageView>(R.id.imageDetail)
        val textTitle = findViewById<TextView>(R.id.textDetailTitle)
        val textDescription = findViewById<TextView>(R.id.textDescription)
        val textContent = findViewById<TextView>(R.id.textContent)
        val textSource = findViewById<TextView>(R.id.textDetailSource)
        val textDate = findViewById<TextView>(R.id.textDetailDate)
        val btnRead = findViewById<Button>(R.id.btnReadArticle)

        // SAFE CAST: Using 'as?' to prevent crash if data is missing or corrupted
        val news = intent.getSerializableExtra("news") as? NewsModel

        if (news == null) {
            Toast.makeText(this, "Error: News details not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        textTitle.text = news.title ?: "No Title"
        textDescription.text = news.description ?: ""
        textContent.text = news.content ?: ""
        textSource.text = "Source: ${news.source?.name ?: "Unknown"}"
        textDate.text = news.publishedAt ?: ""

        Glide.with(this)
            .load(news.image)
            .placeholder(R.drawable.default_img)
            .error(R.drawable.default_img)
            .into(imageNews)

        btnRead.setOnClickListener {
            if (!news.url.isNullOrEmpty()) {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = Uri.parse(news.url)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Link not available", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
