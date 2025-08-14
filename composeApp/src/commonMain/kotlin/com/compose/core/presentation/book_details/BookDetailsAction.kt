package com.compose.core.presentation.book_details

import com.compose.core.domain.Book


interface BookDetailsAction {
    object OnBackIconClick : BookDetailsAction
    object OnFavoriteClick : BookDetailsAction
    data class OnBookSelectedChange(var book: Book) : BookDetailsAction
}