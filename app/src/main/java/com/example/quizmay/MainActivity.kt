package com.example.quizmay

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var spinnerCountry: Spinner
    private lateinit var btnRefresh: Button

    private lateinit var adapter: NewsAdapter
    private var newsList = ArrayList<NewsModel>()

    // Changed "" to null for "ALL" so Retrofit omits the country parameter for global news
    private val countryCodes = mapOf(
        "ALL" to null,
        "Pakistan" to "pk",
        "United States" to "us",
        "United Kingdom" to "gb",
        "India" to "in",
        "Saudi Arabia" to "sa",
        "UAE" to "ae"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        progressBar = findViewById(R.id.progressBar)
        spinnerCountry = findViewById(R.id.spinnerCountry)
        btnRefresh = findViewById(R.id.btnRefresh)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = NewsAdapter(this, newsList)
        recyclerView.adapter = adapter

        val countries = countryCodes.keys.toList()
        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            countries
        )
        spinnerCountry.adapter = spinnerAdapter

        // Set default selection to United States
        spinnerCountry.setSelection(2)

        spinnerCountry.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val selectedCountry = countryCodes[countries[position]]
                    fetchNews(selectedCountry)
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }

        btnRefresh.setOnClickListener {
            val selected = countryCodes[spinnerCountry.selectedItem.toString()]
            fetchNews(selected)
        }
    }

    private fun fetchNews(country: String?) {
        progressBar.visibility = View.VISIBLE

        RetrofitInstance.api.getTopHeadlines(
            country = country,
            apiKey = Constants.API_KEY
        ).enqueue(object : Callback<NewsResponse> {
            override fun onResponse(
                call: Call<NewsResponse>,
                response: Response<NewsResponse>
            ) {
                progressBar.visibility = View.GONE
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null && body.articles != null) {
                        newsList.clear()
                        newsList.addAll(body.articles)
                        adapter.notifyDataSetChanged()
                    } else {
                        Toast.makeText(this@MainActivity, "No news found", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Server Error: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<NewsResponse>, t: Throwable) {
                progressBar.visibility = View.GONE
                Toast.makeText(this@MainActivity, "Network Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
