package com.example.verificador_dias_festivos.features.countryinfo.data.datasources.remote

import com.example.verificador_dias_festivos.core.network.HolidayApi
import com.example.verificador_dias_festivos.features.countryinfo.data.datasources.remote.model.CountryDto
import com.example.verificador_dias_festivos.features.countryinfo.data.datasources.remote.model.HolidayDto

class HolidayRemoteDataSource(private val api: HolidayApi) {

    suspend fun getAvailableCountries(): List<CountryDto> {
        return api.getAvailableCountries()
    }

    suspend fun getPublicHolidays(year: Int, countryCode: String): List<HolidayDto> {
        return api.getPublicHolidays(year, countryCode)
    }

    suspend fun getNextPublicHolidays(countryCode: String): List<HolidayDto> {
        return api.getNextPublicHolidays(countryCode)
    }
}