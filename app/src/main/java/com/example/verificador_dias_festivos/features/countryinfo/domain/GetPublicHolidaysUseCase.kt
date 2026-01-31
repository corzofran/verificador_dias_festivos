package com.example.verificador_dias_festivos.features.countryinfo.domain

import java.util.Calendar

class GetPublicHolidaysUseCase(
    private val repository: HolidayRepository
) {
    suspend operator fun invoke(countryCode: String): Result<List<Holiday>> {
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        return repository.getPublicHolidays(currentYear, countryCode)
    }
}