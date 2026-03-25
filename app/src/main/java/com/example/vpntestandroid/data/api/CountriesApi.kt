package com.example.vpntestandroid.data.api

import com.example.vpntestandroid.domain.model.GetCountriesResponseSchema
import retrofit2.http.GET
import retrofit2.http.Query

interface CountriesApi {

    companion object{
        private const val SERVICE_VERSION = "v3.1"
    }

    @GET("$SERVICE_VERSION/alpha")
    suspend fun getCountries(
        @Query("codes") codes: String,
        @Query("fields") fields: String = "name,flags"
    ): List<GetCountriesResponseSchema>

}