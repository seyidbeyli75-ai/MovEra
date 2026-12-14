package com.example.movera.model


import com.google.gson.annotations.SerializedName

data class VideoResponseModel(
    @SerializedName("id")
    val id: Int? = 0,
    @SerializedName("results")
    val results: List<Result?>? = listOf()
)