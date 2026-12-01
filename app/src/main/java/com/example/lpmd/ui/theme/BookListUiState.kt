package com.example.lpmd.ui

import com.example.lpmd.model.Book

data class BookListUiState(
    val books: List<Book> = emptyList()
)