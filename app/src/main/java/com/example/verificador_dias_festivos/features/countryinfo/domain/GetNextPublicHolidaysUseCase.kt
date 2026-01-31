package com.example.verificador_dias_festivos.features.countryinfo.domain

class GetNextPublicHolidaysUseCase(
    private val repository: HolidayRepository
) {
    suspend operator fun invoke(countryCode: String): Result<List<Holiday>> {
        return repository.getNextPublicHolidays(countryCode)
    }
}