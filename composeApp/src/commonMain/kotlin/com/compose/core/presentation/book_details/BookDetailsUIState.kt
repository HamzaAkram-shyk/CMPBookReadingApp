package com.compose.core.presentation.book_details

import com.compose.core.domain.Book

data class BookDetailsUIState(
    var isLoading: Boolean = false,
    var isFavorite: Boolean = false,
    var book: Book? = null
)
