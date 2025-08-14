package com.compose.core.data.repository

import com.compose.core.data.dto.SearchResponseDto
import com.compose.core.data.mappers.toBook
import com.compose.core.data.network.RemoteBookDataSource
import com.compose.core.domain.Book
import com.compose.core.domain.DataError
import com.compose.core.domain.Result
import com.compose.core.domain.map

class BookRepository(private val remoteBookDataSource: RemoteBookDataSource) {

    suspend fun searchBooks(
        searchQuery: String
    ): Result<List<Book>, DataError.Remote> {
        return remoteBookDataSource
            .searchBooks(searchQuery)
            .map { it.results.map { dto -> dto.toBook() } }
    }

}