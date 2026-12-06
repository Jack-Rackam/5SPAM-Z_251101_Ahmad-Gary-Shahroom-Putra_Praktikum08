package com.veltix.praktikum8

// Repository menjadi satu-satunya pintu ke API. ViewModel tidak menyentuh Retrofit.
class FilmRepository(private val api: FilmApi = ApiClient.filmApi) {

    suspend fun getFilms(
        query: String,
        limit: Int = 20,
        offset: Int = 0
    ): FilmListData {
        // Query kosong dikirim sebagai null agar parameter q tidak muncul.
        val response = api.getFilms(limit, offset, query.takeIf { it.isNotBlank() })
        return response.data ?: error(response.message)
    }

    suspend fun getFilm(id: Int): Film {
        val response = api.getFilm(id)
        return response.data ?: error(response.message)
    }
}