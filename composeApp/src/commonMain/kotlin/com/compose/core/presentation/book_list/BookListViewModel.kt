package com.compose.core.presentation.book_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import bookreaderapp.composeapp.generated.resources.Res

import com.compose.core.data.repository.BookRepository
import com.compose.core.domain.Book
import com.compose.core.domain.asUIText
import com.compose.core.domain.onError
import com.compose.core.domain.onSuccess
import com.compose.core.presentation.UiText
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


class BookListViewModel(private val bookRepository: BookRepository) : ViewModel() {

    private val _state = MutableStateFlow(BookListState())
    val state = _state
        .onStart {
            observeSearchQuery()
        }
        .stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000L),
            _state.value
        )
    private var searchJob: Job? = null
    private var searchResults: List<Book> = emptyList()
    fun onAction(action: BookListAction) {
        when (action) {
            is BookListAction.OnSearchQueryChange -> {
                _state.update { it.copy(searchQuery = action.query) }
            }

            is BookListAction.OnTabSelected -> {
                _state.update { it.copy(selectedTabIndex = action.index) }
            }

            is BookListAction.OnSearchClick -> {
                searchJob?.cancel()
                searchJob = onSearchBooks(state.value.searchQuery)
            }

            else -> Unit
        }
    }


    @OptIn(FlowPreview::class)
    fun observeSearchQuery() {
        state
            .map { it.searchQuery }
            .distinctUntilChanged()
            .debounce(2000L)
            .onEach { query ->
                when {
                    query.isBlank() -> {
                        _state.update {
                            it.copy(
                                errorMessage = if (searchResults.isEmpty()) UiText.DynamicString("Sorry No Books Found") else null,

                                searchResults = searchResults.takeIf { it.isNotEmpty() }
                                    ?: emptyList()
                            )
                        }
                    }

                    query.length >= 2 -> {
                        searchJob?.cancel()
                        searchJob = onSearchBooks(query)
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    private fun onSearchBooks(query: String) =
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            bookRepository.searchBooks(searchQuery = query)
                .onSuccess { response ->
                    searchResults = response
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = null,
                            searchResults = searchResults
                        )
                    }
                }.onError { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.asUIText(),
                            searchResults = emptyList()
                        )
                    }
                }
        }


}