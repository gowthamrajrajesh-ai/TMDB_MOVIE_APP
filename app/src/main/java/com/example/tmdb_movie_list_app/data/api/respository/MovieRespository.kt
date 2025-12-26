package com.example.tmdb_movie_list_app.data.api.respository

import com.example.tmdb_movie_list_app.Retrofit.RetrofitInstance
import com.example.tmdb_movie_list_app.dataclass.DetailedResponse
import com.example.tmdb_movie_list_app.dataclass.MovieDetails
import com.example.tmdb_movie_list_app.utli.Contants

class MovieRespository {
    suspend fun getmovielist(apikey: String
    ): MovieDetails{
        return RetrofitInstance.apikey.getmovies(apikey)
    }


    suspend fun getmoviedetails(apikey: String,id: Int): DetailedResponse{

        return RetrofitInstance.apikey.getmoviedetails(apikey,id)

    }




}