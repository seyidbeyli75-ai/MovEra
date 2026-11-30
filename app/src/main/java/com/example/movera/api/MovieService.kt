package com.example.movera.api

import com.example.movera.model.MovieResponseModelItem
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieService {
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("page")page:Int
    ): Response<MovieResponseModelItem>

    @GET("movie/now_playing")
    suspend fun getNowPlayingMovies(
        @Query("page")page:Int
    ): Response<MovieResponseModelItem>

    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(
        @Query("page")page:Int
    ): Response<MovieResponseModelItem>
}