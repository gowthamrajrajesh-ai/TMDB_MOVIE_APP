package com.example.tmdb_movie_list_app.data.api.respository.Viewmodel

import android.util.Log
import androidx.compose.ui.platform.LocalView
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmdb_movie_list_app.data.api.respository.MovieRespository
import com.example.tmdb_movie_list_app.dataclass.MovieDetails
import com.example.tmdb_movie_list_app.utli.Contants
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieViewmodel: ViewModel() {

    private val respository= MovieRespository()
    var _movies= MutableLiveData<MovieDetails>()
    val movie: LiveData<MovieDetails> = _movies

    init {
        showmovies()
    }

    fun showmovies(){

        viewModelScope.launch {
            try {
                val response = respository.getmovielist(Contants.ApiKey)
                _movies.value=response
                Log.d("API_LOG_SUCCESS",response.toString())

            } catch (e: Exception) {
                Log.d("API_LOG_Fails",e.stackTrace.toString())
                Log.d("API_LOG_Fails",e.message.toString())

            }
        }


    }


}