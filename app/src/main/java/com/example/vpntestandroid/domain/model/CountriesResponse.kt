package com.example.vpntestandroid.domain.model


data class CountriesResponse(
    val flags: CountriesFlags,
    val name: CountriesName,
)

data class CountriesFlags(
    val png: String,
    val svg: String,
    val alt: String,
)

data class CountriesName(
    val common: String,
    val official: String,
)