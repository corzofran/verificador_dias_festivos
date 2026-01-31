package com.example.verificador_dias_festivos.features.countryinfo.presentation

import com.example.verificador_dias_festivos.features.countryinfo.domain.Country
import com.example.verificador_dias_festivos.features.countryinfo.domain.Holiday

data class HolidayUiState(
    val isLoading: Boolean = false,
    val countries: List<Country> = emptyList(),
    val holidays: List<Holiday> = emptyList(),
    val selectedCountry: Country? = null,
    val error: String? = null
)