package com.compose.core.presentation.book_list

import com.compose.core.domain.Book

sealed interface BookListAction {
    data class OnSearchQueryChange(val query: String) : BookListAction
    data class OnBookClick(val book: Book) : BookListAction
    data class OnTabSelected(val index: Int) : BookListAction
    object OnSearchClick : BookListAction
    object RefreshData : BookListAction
}