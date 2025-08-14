package com.compose.core.presentation.book_list


import androidx.compose.foundation.background

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.Tab
import androidx.compose.material.TabRow
import androidx.compose.material.TabRowDefaults
import androidx.compose.material.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.compose.core.domain.Book
import com.compose.core.presentation.DarkBlue
import com.compose.core.presentation.book_list.composables.BookListing
import com.compose.core.presentation.book_list.composables.BookSearchBar
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun RootBookListScreen(
    modifier: Modifier = Modifier,
    viewModel: BookListViewModel,
    onBookClick: (Book) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    BookListScreen(modifier = modifier, state = state) { action ->
        if (action is BookListAction.OnBookClick) {
            onBookClick(action.book)
        } else {
            viewModel.onAction(action)
        }

    }

}


@Composable
fun BookListScreen(
    modifier: Modifier = Modifier, state: BookListState, onAction: (BookListAction) -> Unit
) {
    val keyBoardController = LocalSoftwareKeyboardController.current
    val pageState = rememberPagerState { 2 }
    val searchResultState = rememberLazyListState()
    LaunchedEffect(state.searchResults) {
        searchResultState.animateScrollToItem(0)
    }
    LaunchedEffect(state.selectedTabIndex) {
        pageState.animateScrollToPage(state.selectedTabIndex)
    }

    LaunchedEffect(pageState.currentPage) {
        onAction(BookListAction.OnTabSelected(pageState.currentPage))
    }
    Column(
        modifier = modifier
            .background(DarkBlue)
            .windowInsetsPadding(WindowInsets.displayCutout)
            .padding(top = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        BookSearchBar(
            Modifier.widthIn(max = 450.dp).fillMaxWidth().wrapContentHeight()
                .padding(horizontal = 10.dp), state.searchQuery, onTextChange = {
                onAction(BookListAction.OnSearchQueryChange(it))
            }, onImeSearchClick = {
                keyBoardController?.hide()
                onAction(BookListAction.OnSearchClick)
            })
        Card(
            Modifier.fillMaxWidth().weight(1F).padding(top = 50.dp),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            Column(Modifier.fillMaxSize()) {
                TabRow(
                    selectedTabIndex = state.selectedTabIndex,
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color.White,
                    contentColor = DarkBlue,
                    indicator = { tabPos ->
                        TabRowDefaults.Indicator(
                            color = DarkBlue,
                            modifier = Modifier.tabIndicatorOffset(tabPos[state.selectedTabIndex])
                        )
                    }) {
                    Tab(
                        selected = state.selectedTabIndex == 0, text = {
                            Text("Movies")
                        }, icon = {
                            Icon(
                                Icons.Default.Menu, contentDescription = null
                            )
                        }, onClick = {
                            onAction(BookListAction.OnTabSelected(index = 0))
                        },

                        unselectedContentColor = Color.Gray
                    )


                    Tab(
                        selected = state.selectedTabIndex == 1, text = {
                            Text("Favorites")
                        }, icon = {
                            Icon(
                                Icons.Default.Favorite, contentDescription = null
                            )
                        }, onClick = {
                            onAction(BookListAction.OnTabSelected(index = 1))
                        }, unselectedContentColor = Color.Gray
                    )


                }

                HorizontalPager(state = pageState, Modifier.fillMaxSize()) { pageIndex ->

                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        when {
                            state.isLoading -> {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    CircularProgressIndicator(
                                        Modifier.size(
                                            50.dp
                                        ), color = Color.Green
                                    )
                                    Text(
                                        text = "Fetching...",
                                        modifier = Modifier.padding(top = 10.dp)
                                    )
                                }


                            }

                            pageIndex == 0 -> {
                                if (state.searchResults.isNotEmpty()) {
                                    BookListing(
                                        modifier = Modifier.fillMaxSize(),
                                        books = state.searchResults,
                                        scrollState = searchResultState
                                    ) { currentBook ->
                                        onAction(BookListAction.OnBookClick(currentBook))
                                    }
                                } else if (state.errorMessage != null) {
                                    Text(
                                        text = "Opps! ${state.errorMessage.asString()}",
                                        modifier = Modifier.padding(top = 10.dp),
                                        color = Color.Red,
                                        fontSize = 20.sp
                                    )
                                }

                            }

                            pageIndex == 1 -> {
                                Box(
                                    Modifier.fillMaxSize().padding(20.dp)
                                        .background(Color.Green, shape = RoundedCornerShape(20.dp)),

                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "PageNo: $pageIndex",
                                        fontSize = 30.sp,
                                        color = Color.White
                                    )
                                }
                            }

                            else -> Text("Nothing")
                        }

                    }

                }


            }

            //CardView
        }


    }

}


@Composable
@Preview
fun BookScreenPreview() {
    BookListScreen(state = BookListState()) { action ->

    }
}