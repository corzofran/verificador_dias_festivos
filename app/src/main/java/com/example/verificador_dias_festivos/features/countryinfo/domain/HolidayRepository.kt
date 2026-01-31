package com.example.verificador_dias_festivos.features.countryinfo.domain

interface HolidayRepository {
    suspend fun getAvailableCountries(): Result<List<Country>>
    suspend fun getPublicHolidays(year: Int, countryCode: String): Result<List<Holiday>>
    suspend fun getNextPublicHolidays(countryCode: String): Result<List<Holiday>>
}