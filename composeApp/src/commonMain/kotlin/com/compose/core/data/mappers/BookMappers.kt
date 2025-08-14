package com.compose.core.data.mappers

import com.compose.core.data.dto.SearchBookDto
import com.compose.core.data.dto.SearchResponseDto
import com.compose.core.domain.Book


fun SearchBookDto.toBook(): Book {
    return Book(
        bookId = id,
        bookTitle = title,
        imageUrl = "https://covers.openlibrary.org/b/id/${coverAlternativeKey}-L.jpg",
        authors = authorName ?: emptyList(),
        languages = language ?: emptyList(),
        description = "",
        firstPublishYear = firstPublishYear.toString(),
        ratingCount = ratingCount,
        averageRating = averageRating,
        numEditions = numPagesMedian ?: 4,
        numPages = 2
    )
}