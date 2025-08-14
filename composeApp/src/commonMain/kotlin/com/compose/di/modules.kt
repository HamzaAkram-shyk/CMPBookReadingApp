package com.compose.di

import com.compose.SelectViewModel
import com.compose.core.data.HttpClientFactory
import com.compose.core.data.network.RemoteBookDataSource
import com.compose.core.data.network.RemoteDataSource
import com.compose.core.data.repository.BookRepository
import com.compose.core.presentation.book_list.BookListViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val sharedModule = module {
    single {
        HttpClientFactory.create(get())
    }
    singleOf(::RemoteBookDataSource).bind<RemoteDataSource>()
    singleOf(::BookRepository)
    viewModelOf(::BookListViewModel)
    viewModelOf(::SelectViewModel)

}

expect val platformModule: Module