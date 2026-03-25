package com.example.vpntestandroid.data.mapper

import com.example.vpntestandroid.app.mapper.Mapper
import com.example.vpntestandroid.domain.model.CountriesFlags
import com.example.vpntestandroid.domain.model.CountriesName
import com.example.vpntestandroid.domain.model.CountriesResponse
import com.example.vpntestandroid.domain.model.GetCountriesResponseSchema
import javax.inject.Inject

class GetCountriesResponseSchemaToCountriesResponseMapper @Inject constructor(
): Mapper<List<GetCountriesResponseSchema>, List<CountriesResponse>> {
    override fun invoke(from: List<GetCountriesResponseSchema>): List<CountriesResponse> {
        return from.map { schema ->
            CountriesResponse(
                flags = CountriesFlags(
                    png = schema.flags.png,
                    svg = schema.flags.svg,
                    alt = schema.flags.alt,
                ),
                name = CountriesName(
                    common = schema.name.common,
                    official = schema.name.official,
                )
            )
        }
    }
}