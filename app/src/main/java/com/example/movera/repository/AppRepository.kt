package com.example.movera.repository

import android.util.Log.e
import com.example.movera.api.MovieService
import com.example.movera.api.Resource
import com.example.movera.model.MovieResponseModel
import com.example.movera.model.MovieResponseModelItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AppRepository @Inject constructor(
    private val movieService: MovieService
) {

    fun getTopMovies(): Flow<Resource<List<MovieResponseModelItem>>> = flow {
        emit(Resource.Loading)
        try {
            val response = movieService.getTopRatedMovies(page = 1)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Resource.Success(listOf(body)))
                } else {
                    emit(Resource.Error("Empty response"))
                }

            }else{
                emit(Resource.Error("error"))
            }
        }catch (e: Exception){
            emit(Resource.Error("error"))
        }

    }


    fun getPopulaMovies(): Flow<Resource<List<MovieResponseModelItem>>> = flow {
        emit(Resource.Loading)
        try {
            val response = movieService.getPopularMovies(page = 1)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Resource.Success(listOf(body)))
                } else {
                    emit(Resource.Error("Empty response"))
                }

            }else{
                emit(Resource.Error("error"))
            }
        }catch (e: Exception){
            emit(Resource.Error("error"))
        }

    }

    fun getPlayingMovies(): Flow<Resource<List<MovieResponseModelItem>>> = flow {
        emit(Resource.Loading)
        try {
            val response = movieService.getNowPlayingMovies(page = 1)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Resource.Success(listOf(body)))
                } else {
                    emit(Resource.Error("Empty response"))
                }

            }else{
                emit(Resource.Error("error"))
            }
        }catch (e: Exception){
            emit(Resource.Error("error"))
        }

    }





}