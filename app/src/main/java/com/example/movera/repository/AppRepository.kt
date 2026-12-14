package com.example.movera.repository

import com.example.movera.model.DetailResponseModel
import com.example.movera.api.MovieService
import com.example.movera.api.Resource
import com.example.movera.model.CommentsResponseModel
import com.example.movera.model.CreditsResponseModel
import com.example.movera.model.MovieResponseModelItem
import com.example.movera.model.PersonMoviesResponseModel
import com.example.movera.model.VideoResponseModel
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


     fun getMovieDetail(id: Int): Flow<Resource<DetailResponseModel>> = flow {
        emit(Resource.Loading)
        try {
            val response = movieService.getMovieDetail(id)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Resource.Success(body))
                }
            } else {
                emit(Resource.Error(response.message().ifBlank { "Film detalları yüklənmədi" }))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Xəta baş verdi"))
        }
    }

     fun getMovieCredits(id: Int): Flow<Resource<CreditsResponseModel>> = flow {
        emit(Resource.Loading)
        try {
            val response = movieService.getMovieCredits(id)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Resource.Success(body))
                }
            } else {
                emit(Resource.Error(response.message().ifBlank { "Heyət məlumatları yüklənmədi" }))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Xəta baş verdi"))
        }
    }

     fun getMovieVideos(id: Int): Flow<Resource<VideoResponseModel>> = flow {
        emit(Resource.Loading)
        try {
            val response = movieService.getMovieVideos(id)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Resource.Success(body))
                }
            } else {
                emit(Resource.Error(response.message().ifBlank { "Videolar yüklənmədi" }))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Xəta baş verdi"))
        }
    }

    fun getActorMovies(personId: Int): Flow<Resource<PersonMoviesResponseModel>> = flow {
        emit(Resource.Loading)
        try {
            val response = movieService.getPersonMovies(personId)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Resource.Success(body))
                }
                else { emit(Resource.Error("Məlumat boşdur")) }
            } else {
                emit(Resource.Error(response.message().ifBlank { "Filmler yüklənmədi" }))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Xəta baş verdi"))
        }
    }

    fun getComments(movieId: Int): Flow<Resource<CommentsResponseModel>> = flow {
        emit(Resource.Loading)
        try {
            val response = movieService.getComments(movieId)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Resource.Success(body))
                } else {
                    emit(Resource.Error("Məlumat boşdur"))
                }
            } else {
                emit(Resource.Error(response.message().ifBlank { "Şərhlər yüklənmədi" }))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Xəta baş verdi"))
        }
    }





}