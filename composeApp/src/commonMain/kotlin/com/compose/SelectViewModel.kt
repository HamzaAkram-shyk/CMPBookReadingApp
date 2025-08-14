package com.compose

import androidx.lifecycle.ViewModel
import com.compose.core.domain.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SelectViewModel : ViewModel() {
    private val _selectedBook = MutableStateFlow<Book?>(null)
    val selectBook = _selectedBook.asStateFlow()

    fun onSelectBook(book: Book?){
        _selectedBook.value = book
    }
}