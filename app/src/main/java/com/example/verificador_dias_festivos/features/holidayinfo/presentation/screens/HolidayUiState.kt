package com.example.verificador_dias_festivos.features.holidayinfo.presentation.screens

import com.example.verificador_dias_festivos.features.holidayinfo.domain.entities.Holiday

sealed interface HolidayUiState {
    object Loading : HolidayUiState
    data class Success(
        val holidays: List<Holiday>,
        val isTodayHoliday: Boolean = false
    ) : HolidayUiState
    data class Error(val message: String) : HolidayUiState
}
