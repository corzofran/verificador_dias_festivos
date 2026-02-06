package com.example.verificador_dias_festivos.features.holidayinfo.domain.repositories

import com.example.verificador_dias_festivos.features.holidayinfo.domain.entities.Holiday

interface HolidayRepository {
    suspend fun getPublicHolidays(year: Int, countryCode: String): List<Holiday>
    suspend fun getNextPublicHolidays(countryCode: String): List<Holiday>
}
