package com.example.movera.api

import com.example.movera.model.MovieResponseModelItem

sealed  class Resource<out T> {
    data class Success<out T>(val data: List<MovieResponseModelItem>): Resource< T>()

    data class Error(val message: String): Resource<Nothing>()
    object Loading: Resource<Nothing>()
}