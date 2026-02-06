package com.example.verificador_dias_festivos.features.holidayinfo.data.datasources.remote.mapper

import com.example.verificador_dias_festivos.features.holidayinfo.data.datasources.remote.model.HolidayDto
import com.example.verificador_dias_festivos.features.holidayinfo.domain.entities.Holiday

fun HolidayDto.toDomain(): Holiday {
    return Holiday(
        date = this.date,
        localName = this.localName,
        name = this.name,
        countryCode = this.countryCode
    )
}
