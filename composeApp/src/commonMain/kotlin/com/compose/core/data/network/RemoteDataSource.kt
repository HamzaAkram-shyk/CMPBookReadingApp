package com.compose.core.data.network

import com.compose.core.data.dto.SearchResponseDto
import com.compose.core.domain.DataError
import com.compose.core.domain.Result

interface RemoteDataSource {

    suspend fun searchBooks(
        searchQuery: String,
        resultLimit: Int? = null
    ): Result<SearchResponseDto, DataError.Remote>
}