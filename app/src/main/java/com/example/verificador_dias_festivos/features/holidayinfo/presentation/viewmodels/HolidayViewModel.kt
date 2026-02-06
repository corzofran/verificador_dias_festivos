package com.example.verificador_dias_festivos.features.holidayinfo.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.verificador_dias_festivos.features.holidayinfo.domain.usecases.CheckIfTodayIsHolidayUseCase
import com.example.verificador_dias_festivos.features.holidayinfo.domain.usecases.GetNextPublicHolidaysUseCase
import com.example.verificador_dias_festivos.features.holidayinfo.presentation.screens.HolidayUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HolidayViewModel(
    private val getNextPublicHolidaysUseCase: GetNextPublicHolidaysUseCase,
    private val checkIfTodayIsHolidayUseCase: CheckIfTodayIsHolidayUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<HolidayUiState>(HolidayUiState.Loading)
    val uiState: StateFlow<HolidayUiState> = _uiState

    init {
        fetchData("MX")
    }

    fun fetchData(countryCode: String) {
        viewModelScope.launch {
            _uiState.value = HolidayUiState.Loading
            try {
                val holidays = getNextPublicHolidaysUseCase(countryCode)
                val isToday = checkIfTodayIsHolidayUseCase(countryCode)
                _uiState.value = HolidayUiState.Success(holidays, isToday)
            } catch (e: Exception) {
                _uiState.value = HolidayUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}
