package com.compose.core.presentation.book_list.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.compose.core.domain.Book


@Composable
fun BookListing(
    modifier: Modifier = Modifier,
    books: List<Book>,
    scrollState: LazyListState = rememberLazyListState(),
    onClick: (Book) -> Unit,
) {
    LazyColumn(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(18.dp),
        state = scrollState,
    ) {
        items(items = books, key = { it.bookId }) { book ->
            BookListItem(
                Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth(),
                book = book
            ) {
                onClick(book)
            }
        }
    }
}