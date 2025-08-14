package com.compose.core.domain

 data class Book(
    val bookId: String,
    val bookTitle: String,
    val imageUrl: String,
    val description: String?,
    val firstPublishYear: String?,
    val authors: List<String>,
    val languages: List<String>,
    val averageRating: Double?,
    val ratingCount: Int?,
    val numPages: Int?,
    val numEditions: Int
)
