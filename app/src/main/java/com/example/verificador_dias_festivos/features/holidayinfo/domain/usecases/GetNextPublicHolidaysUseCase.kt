package com.example.verificador_dias_festivos.features.holidayinfo.domain.usecases

import com.example.verificador_dias_festivos.features.holidayinfo.domain.entities.Holiday
import com.example.verificador_dias_festivos.features.holidayinfo.domain.repositories.HolidayRepository

class GetNextPublicHolidaysUseCase(private val holidayRepository: HolidayRepository) {
    suspend operator fun invoke(countryCode: String): List<Holiday> {
        return holidayRepository.getNextPublicHolidays(countryCode)
    }
}
