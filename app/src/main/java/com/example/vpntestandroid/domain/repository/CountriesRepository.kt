package com.example.vpntestandroid.domain.repository

import com.example.vpntestandroid.domain.model.CountriesResponse

interface CountriesRepository {
    suspend fun getCountries(): List<CountriesResponse>
}