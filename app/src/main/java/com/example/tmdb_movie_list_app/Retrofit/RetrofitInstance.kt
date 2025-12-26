package com.example.tmdb_movie_list_app.Retrofit

import com.example.tmdb_movie_list_app.utli.Contants
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    //  work in progresss for bearer token
    val apikey: TmdbApi by lazy {
        Retrofit.Builder()
            .baseUrl(Contants.base_Url)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TmdbApi::class.java)
    }


}