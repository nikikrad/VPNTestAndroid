package com.example.vpntestandroid.domain.usecase

import com.example.vpntestandroid.domain.model.CountriesResponse
import com.example.vpntestandroid.domain.repository.CountriesRepository
import javax.inject.Inject

class GetCountriesUseCaseImpl @Inject constructor(
    private val repository: CountriesRepository
): GetCountriesUseCase {
    override suspend fun invoke(): List<CountriesResponse> {
        return repository.getCountries()
    }
}