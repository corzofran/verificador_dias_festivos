package com.example.verificador_dias_festivos.features.countryinfo.data.datasources.remote.mapper

import com.example.verificador_dias_festivos.features.countryinfo.data.datasources.remote.model.HolidayDto
import com.example.verificador_dias_festivos.features.countryinfo.domain.Holiday

fun HolidayDto.toDomain(): Holiday {
    return Holiday(
        date = date,
        localName = localName,
        name = name,
        countryCode = countryCode,
        isGlobal = global,
        types = types ?: emptyList()
    )
}

fun List<HolidayDto>.toDomain(): List<Holiday> {
    return map { it.toDomain() }
}