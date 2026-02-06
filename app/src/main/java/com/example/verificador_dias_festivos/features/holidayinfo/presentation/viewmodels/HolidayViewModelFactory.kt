package com.example.verificador_dias_festivos.features.holidayinfo.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.verificador_dias_festivos.features.holidayinfo.domain.usecases.CheckIfTodayIsHolidayUseCase
import com.example.verificador_dias_festivos.features.holidayinfo.domain.usecases.GetNextPublicHolidaysUseCase

class HolidayViewModelFactory(
    private val getNextPublicHolidaysUseCase: GetNextPublicHolidaysUseCase,
    private val checkIfTodayIsHolidayUseCase: CheckIfTodayIsHolidayUseCase
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HolidayViewModel::class.java)) {
            return HolidayViewModel(
                getNextPublicHolidaysUseCase,
                checkIfTodayIsHolidayUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
