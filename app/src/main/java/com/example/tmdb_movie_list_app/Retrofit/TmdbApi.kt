package com.example.tmdb_movie_list_app.Retrofit

import com.example.tmdb_movie_list_app.dataclass.DetailedResponse
import com.example.tmdb_movie_list_app.dataclass.MovieDetails
import retrofit2.http.GET
import retrofit2.http.Query

interface TmdbApi {
    @GET("movie/popular?")
    suspend fun getmovies(
        @Query("api_key") apikey: String,
//        @Query("language") language: String="eu-US",
//        @Query("page")  page: Int=1
    ) : MovieDetails


    @GET("movie/{MOVIE_ID}?")
suspend fun  getmoviedetails(
        @Query("api_key") apikey: String,
        @Query("MOVIE_ID") id: Int
): DetailedResponse







}