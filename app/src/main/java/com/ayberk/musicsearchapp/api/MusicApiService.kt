package com.ayberk.musicsearchapp.api

import com.ayberk.musicsearchapp.model.ItunesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MusicApiService {

    @GET("search")
    suspend fun searchAlbums(
        @Query("term") artistName: String,
        @Query("entity") entity: String = "album"
    ): ItunesResponse
}