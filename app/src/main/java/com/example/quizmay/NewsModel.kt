package com.example.quizmay

import java.io.Serializable

data class NewsModel(
    val title: String?,
    val description: String?,
    val content: String?,
    val image: String?,
    val url: String?,
    val publishedAt: String?,
    val source: SourceModel?
) : Serializable