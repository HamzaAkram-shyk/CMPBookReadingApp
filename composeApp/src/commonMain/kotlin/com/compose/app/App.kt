package com.compose.app

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.getValue
import com.compose.SelectViewModel
import com.compose.core.presentation.book_details.BookDetailsScreen
import com.compose.core.presentation.book_list.RootBookListScreen
import com.compose.core.presentation.book_list.BookListViewModel
import com.compose.navigation.Route
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel


@Composable
@Preview
fun App() {
    MaterialTheme {
        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = Route.BookGraph
        ) {
            navigation<Route.BookGraph>(startDestination = Route.BookList) {
                composable<Route.BookList>(
                    exitTransition = { slideOutHorizontally() },
                    popEnterTransition = { slideInHorizontally() }
                ) {
                    val viewModel = koinViewModel<BookListViewModel>()
                    val selectBookViewModel = it.sharedKoinViewModel<SelectViewModel>(navController)
                    LaunchedEffect(true) {
                        selectBookViewModel.onSelectBook(null)
                    }
                    RootBookListScreen(
                        modifier = Modifier.fillMaxSize(),
                        viewModel = viewModel
                    ) { book ->
                        navController.navigate(Route.BookDetail(book.bookId))
                        selectBookViewModel.onSelectBook(book)
                    }
                }
                composable<Route.BookDetail>(
                    enterTransition = {
                        slideInHorizontally { initialState ->
                            initialState
                        }
                    },
                    exitTransition = {
                        slideOutHorizontally { initialState ->
                            initialState
                        }
                    }
                ) {
                    val selectBookViewModel = it.sharedKoinViewModel<SelectViewModel>(navController)
                    val selectedBook by selectBookViewModel.selectBook.collectAsStateWithLifecycle()
                    BookDetailsScreen(
                        book = selectedBook,
                        onBackClick = {
                            navController.popBackStack()
                        },
                        onFavoriteClick = { isFav -> }
                    )
                }
            }

        }
    }
}


@Composable
private inline fun <reified T : ViewModel> NavBackStackEntry.sharedKoinViewModel(navController: NavController): T {
    val navGraphRoute = destination.parent?.route ?: return koinViewModel<T>()
    val parentEntry = remember(this) {
        navController.getBackStackEntry(navGraphRoute)
    }
    return koinViewModel(viewModelStoreOwner = parentEntry)
}