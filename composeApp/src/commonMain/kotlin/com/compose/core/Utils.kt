package com.compose.core

import com.compose.core.domain.Book

object Utils {

    fun getBooks(): List<Book> {
        return (1..50).map { num ->
            Book(
                bookTitle = "$num: KMM Multiplatform",
                authors = listOf("Hamza Akram"),
                averageRating = 7.8 / num,
                bookId = "$num",
                imageUrl = "https:www.google.$num",
                numEditions = 2,
                languages = listOf("English"),
                description = "ejdbeiwubfwe",
                firstPublishYear = "03-11-2009",
                ratingCount = (4 / num).toInt(),
                numPages = 3,
            )
        }
    }

    const val BASE_URL = "https://openlibrary.org"

}