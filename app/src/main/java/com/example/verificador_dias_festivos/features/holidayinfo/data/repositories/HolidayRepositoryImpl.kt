package com.example.verificador_dias_festivos.features.holidayinfo.data.repositories

import com.example.verificador_dias_festivos.core.network.HolidayApi
import com.example.verificador_dias_festivos.features.holidayinfo.data.datasources.remote.mapper.toDomain
import com.example.verificador_dias_festivos.features.holidayinfo.domain.entities.Holiday
import com.example.verificador_dias_festivos.features.holidayinfo.domain.repositories.HolidayRepository

class HolidayRepositoryImpl(private val holidayApi: HolidayApi) : HolidayRepository {
    override suspend fun getPublicHolidays(year: Int, countryCode: String): List<Holiday> {
        return holidayApi.getPublicHolidays(year, countryCode).map { it.toDomain() }
    }

    override suspend fun getNextPublicHolidays(countryCode: String): List<Holiday> {
        return holidayApi.getNextPublicHolidays(countryCode).map { it.toDomain() }
    }
}
