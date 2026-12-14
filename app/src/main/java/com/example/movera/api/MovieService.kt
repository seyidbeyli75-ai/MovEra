package com.example.movera.api

import com.example.movera.model.CommentsResponseModel
import com.example.movera.model.DetailResponseModel
import com.example.movera.model.CreditsResponseModel
import com.example.movera.model.MovieResponseModelItem
import com.example.movera.model.PersonMoviesResponseModel
import com.example.movera.model.VideoResponseModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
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

    @GET("movie/{id}")
    suspend fun getMovieDetail(
        @Path("id") id: Int
    ): Response<DetailResponseModel>

    @GET("movie/{id}/videos")
    suspend fun getMovieVideos(
        @Path("id") id: Int
    ): Response<VideoResponseModel>

    @GET("movie/{id}/credits")
    suspend fun getMovieCredits(
        @Path("id") id: Int
    ): Response<CreditsResponseModel>

    @GET("movie/{id}/recommendations")
    suspend fun getSimilarMovies(
        @Path("id") id: Int,
        @Query("page") page: Int = 1
    ): Response<MovieResponseModelItem>

    @GET("person/{person_id}/movie_credits")
    suspend fun getPersonMovies(
        @Path("person_id") personId: Int
    ): Response<PersonMoviesResponseModel>

    @GET("movie/{movie_id}/reviews")
    suspend fun getComments(
        @Path("movie_id") movieId: Int
    ): Response<CommentsResponseModel>
}