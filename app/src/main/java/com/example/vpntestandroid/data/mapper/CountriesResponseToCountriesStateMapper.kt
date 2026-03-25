package com.example.vpntestandroid.data.mapper

import com.example.vpntestandroid.app.mapper.Mapper
import com.example.vpntestandroid.domain.model.CountriesResponse
import com.example.vpntestandroid.ui.vpn.CountriesState
import javax.inject.Inject

class CountriesResponseToCountriesStateMapper @Inject constructor(
): Mapper<List<CountriesResponse>, List<CountriesState>> {
    override fun invoke(from: List<CountriesResponse>): List<CountriesState> {
        return from.map { item ->
            CountriesState(
                flag = item.flags.png,
                name = item.name.common,
            )
        }
    }
}