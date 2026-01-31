package com.example.verificador_dias_festivos.features.countryinfo.domain

class GetAvailableCountriesUseCase(
    private val repository: HolidayRepository
) {
    suspend operator fun invoke(): Result<List<Country>> {
        return repository.getAvailableCountries()
    }
}