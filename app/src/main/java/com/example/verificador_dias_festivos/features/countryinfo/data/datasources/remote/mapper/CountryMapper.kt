package com.example.verificador_dias_festivos.features.countryinfo.data.datasources.remote.mapper

import com.example.verificador_dias_festivos.features.countryinfo.data.datasources.remote.model.CountryDto
import com.example.verificador_dias_festivos.features.countryinfo.domain.Country

fun CountryDto.toDomain(): Country {
    return Country(
        code = countryCode,
        name = name
    )
}

fun List<CountryDto>.toDomain(): List<Country> {
    return map { it.toDomain() }
}