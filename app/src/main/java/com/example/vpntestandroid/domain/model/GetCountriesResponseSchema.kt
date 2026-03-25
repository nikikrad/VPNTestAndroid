package com.example.vpntestandroid.domain.model

import com.google.gson.annotations.SerializedName

data class GetCountriesResponseSchema(
    @SerializedName("flags")
    val flags: GetCountriesFlagsResponseSchema,
    @SerializedName("name")
    val name: GetCountriesNameResponseSchema,
)

data class GetCountriesFlagsResponseSchema(
    @SerializedName("png")
    val png: String,
    @SerializedName("svg")
    val svg: String,
    @SerializedName("alt")
    val alt: String,
)

data class GetCountriesNameResponseSchema(
    @SerializedName("common")
    val common: String,
    @SerializedName("official")
    val official: String,
)