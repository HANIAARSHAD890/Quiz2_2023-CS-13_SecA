package com.example.quizmay

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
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

        val news = intent.getSerializableExtra("news") as NewsModel

        textTitle.text = news.title
        textDescription.text = news.description
        textContent.text = news.content
        textSource.text = news.source.name
        textDate.text = news.publishedAt

        Glide.with(this)
            .load(news.image)
            .placeholder(R.drawable.default_img)
            .error(R.drawable.default_img)
            .into(imageNews)

        btnRead.setOnClickListener {

            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(news.url)
            startActivity(intent)
        }
    }
}