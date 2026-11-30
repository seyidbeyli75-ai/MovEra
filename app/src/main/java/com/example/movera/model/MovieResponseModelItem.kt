package com.example.movera.model


import com.google.gson.annotations.SerializedName

data class MovieResponseModelItem(
    @SerializedName("dates")
    val dates: Dates? = Dates(),
    @SerializedName("page")
    val page: Int? = 0,
    @SerializedName("results")
    val results: List<MovieResponseModel?>? = listOf(),
    @SerializedName("total_pages")
    val totalPages: Int? = 0,
    @SerializedName("total_results")
    val totalResults: Int? = 0
)