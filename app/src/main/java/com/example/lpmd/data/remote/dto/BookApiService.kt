package com.example.lpmd.data.remote.dto

import com.example.lpmd.data.remote.dto.BooksResponseDto
import retrofit2.http.GET

interface BookApiService {
    @GET("books/")
    suspend fun getBooks(): BooksResponseDto
}