package com.compose.core.data.network

import com.compose.core.Utils.BASE_URL
import com.compose.core.data.dto.SearchResponseDto
import com.compose.core.data.onSafeApiCall
import com.compose.core.domain.Book
import com.compose.core.domain.DataError
import com.compose.core.domain.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class RemoteBookDataSource(val httpClient: HttpClient) : RemoteDataSource {

    override suspend fun searchBooks(
        searchQuery: String,
        resultLimit: Int?
    ): Result<SearchResponseDto, DataError.Remote> {
        return onSafeApiCall {
            httpClient.get(
                urlString = "$BASE_URL/search.json"
            ) {
                parameter("q", searchQuery)
                parameter("limit", resultLimit)
                parameter("language", "eng")
                parameter(
                    "fields",
                    "key,title,language,author_key,author_name,ebook_access,edition_count,first_publish_year,has_fulltext,cover_edition_key,cover_i,ratings_average,ratings_count,number_of_pages_median"
                )
            }
        }
    }

}

