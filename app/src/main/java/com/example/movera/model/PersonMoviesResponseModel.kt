package com.example.movera.model


import com.google.gson.annotations.SerializedName

data class PersonMoviesResponseModel(
    @SerializedName("cast")
    val cast: List<CastX>? = listOf(),
    @SerializedName("crew")
    val crew: List<CrewX>? = listOf(),
    @SerializedName("id")
    val id: Int? = 0
)