package com.ayberk.musicsearchapp.model

import com.google.gson.annotations.SerializedName


data class Album(
    @SerializedName("collectionName")
    val albumName: String,
    @SerializedName("artistName")
    val artistName: String,

    @SerializedName("artworkUrl100")
    val artworkUrl: String,

    @SerializedName("releaseDate")
    val releaseDate: String
)
