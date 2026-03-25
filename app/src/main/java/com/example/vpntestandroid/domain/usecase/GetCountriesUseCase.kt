package com.example.vpntestandroid.domain.usecase

import com.example.vpntestandroid.domain.model.CountriesResponse

interface GetCountriesUseCase {
    suspend operator fun invoke(): List<CountriesResponse>
}