package com.compose.navigation

import kotlinx.serialization.Serializable

sealed interface Route {

    @Serializable
    object BookList : Route

    @Serializable
    data class BookDetail(val id: String) : Route

    @Serializable
    object BookGraph: Route
}