package com.veltix.praktikum8

// Satu tipe untuk seluruh keadaan layar. Layar tidak lagi menyimpan status sendiri.
sealed interface FilmUiState {

    data object Loading : FilmUiState

    data class Success(
        val films: List<Film>,
        val total: Int
    ) : FilmUiState

    data class Error(val message: String) : FilmUiState
}