package com.ayberk.musicsearchapp.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayberk.musicsearchapp.api.RetrofitClient
import com.ayberk.musicsearchapp.model.Album
import kotlinx.coroutines.launch

class MusicViewModel : ViewModel() {


    val albums = MutableLiveData<List<Album>>()


    fun search(artistName: String) {

        viewModelScope.launch {
            try {

                val response = RetrofitClient.apiService.searchAlbums(artistName)


                albums.value = response.results
            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }
}