package com.example.verificador_dias_festivos.features.countryinfo.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.verificador_dias_festivos.features.countryinfo.domain.Country
import com.example.verificador_dias_festivos.features.countryinfo.domain.GetAvailableCountriesUseCase
import com.example.verificador_dias_festivos.features.countryinfo.domain.GetPublicHolidaysUseCase
import com.example.verificador_dias_festivos.features.countryinfo.presentation.HolidayUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HolidayViewModel(
    private val getAvailableCountriesUseCase: GetAvailableCountriesUseCase,
    private val getPublicHolidaysUseCase: GetPublicHolidaysUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HolidayUiState())
    val uiState: StateFlow<HolidayUiState> = _uiState.asStateFlow()

    init {
        loadCountries()
    }

    fun loadCountries() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            getAvailableCountriesUseCase()
                .onSuccess { countries ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            countries = countries,
                            error = null
                        )
                    }
                }
                .onFailure { exception ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = exception.message ?: "Error desconocido"
                        )
                    }
                }
        }
    }

    fun selectCountry(country: Country) {
        _uiState.update { it.copy(selectedCountry = country) }
        loadHolidays(country.code)
    }

    private fun loadHolidays(countryCode: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            getPublicHolidaysUseCase(countryCode)
                .onSuccess { holidays ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            holidays = holidays,
                            error = null
                        )
                    }
                }
                .onFailure { exception ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = exception.message ?: "Error al cargar festivos"
                        )
                    }
                }
        }
    }

    fun refresh() {
        _uiState.value.selectedCountry?.let { country ->
            loadHolidays(country.code)
        } ?: loadCountries()
    }
}