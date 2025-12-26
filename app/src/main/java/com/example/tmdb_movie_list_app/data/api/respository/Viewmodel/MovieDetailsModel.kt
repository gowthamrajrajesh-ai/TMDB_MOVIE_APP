package com.example.tmdb_movie_list_app.data.api.respository.Viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmdb_movie_list_app.data.api.respository.MovieRespository
import com.example.tmdb_movie_list_app.dataclass.DetailedResponse
import com.example.tmdb_movie_list_app.utli.Contants
import kotlinx.coroutines.launch

class MovieDetailsModel: ViewModel() {

    private val respository= MovieRespository()

    private val _moviedetails= MutableLiveData<DetailedResponse>()

    val moviedetails: LiveData<DetailedResponse> = _moviedetails

    val id: Int?=null


// init {
//     moviedetails(id)
// }

    fun moviedetails(id: Int){
        viewModelScope.launch {
            try {
                val response = respository.getmoviedetails(Contants.ApiKey, id)
                _moviedetails.value=response

                Log.d("API_LOG_SUCCESS",response.toString())


            } catch (e: Exception) {
                Log.d("API_LOG_SUCCESS",e.toString())
                Log.d("API_LOG_SUCCESS",e.localizedMessage)


            }

        }

    }





}