package com.veltix.praktikum8

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class FilmViewModel(
    private val repository: FilmRepository = FilmRepository()
) : ViewModel() {

    private val _state = MutableStateFlow<FilmUiState>(FilmUiState.Loading)
    val state: StateFlow<FilmUiState> = _state.asStateFlow()

    private var query = ""

    init {
        load()
    }

    // viewModelScope hidup melewati rotasi, baru berhenti saat ViewModel dibersihkan.
    fun load(term: String = query) {
        query = term
        _state.value = FilmUiState.Loading
        viewModelScope.launch {
            try {
                val data = repository.getFilms(term)
                _state.value = FilmUiState.Success(data.items, data.total)
            } catch (e: HttpException) {
                _state.value = FilmUiState.Error("Gagal memuat (kode ${e.code()})")
            } catch (e: IOException) {
                _state.value = FilmUiState.Error("Tidak dapat terhubung ke server")
            } catch (e: IllegalStateException) {
                _state.value = FilmUiState.Error(e.message ?: "Respons tidak dikenali")
            }
        }
    }
}