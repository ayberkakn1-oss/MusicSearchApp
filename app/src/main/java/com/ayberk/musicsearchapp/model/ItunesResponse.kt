package com.ayberk.musicsearchapp.model

import com.google.gson.annotations.SerializedName

data class ItunesResponse(
    @SerializedName("results")
    val results: List<Album>
)