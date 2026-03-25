package com.example.vpntestandroid.domain.repository

import com.example.vpntestandroid.data.api.CountriesApi
import com.example.vpntestandroid.data.mapper.GetCountriesResponseSchemaToCountriesResponseMapper
import com.example.vpntestandroid.domain.model.CountriesResponse
import com.example.vpntestandroid.ui.vpn.Countries
import javax.inject.Inject

class CountriesRepositoryImpl @Inject constructor(
    private val service: CountriesApi,
    private val getCountriesResponseSchemaToCountriesResponseMapper: GetCountriesResponseSchemaToCountriesResponseMapper
): CountriesRepository {

    override suspend fun getCountries(): List<CountriesResponse> {
        return getCountriesResponseSchemaToCountriesResponseMapper(
            service.getCountries(
                "DE,JP,US,NL"
            )
        )
    }

}