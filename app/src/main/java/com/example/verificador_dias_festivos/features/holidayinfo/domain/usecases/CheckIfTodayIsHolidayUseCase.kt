package com.example.verificador_dias_festivos.features.holidayinfo.domain.usecases

import com.example.verificador_dias_festivos.features.holidayinfo.domain.repositories.HolidayRepository
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CheckIfTodayIsHolidayUseCase(private val holidayRepository: HolidayRepository) {
    suspend operator fun invoke(countryCode: String): Boolean {
        val year = SimpleDateFormat("yyyy", Locale.getDefault()).format(Date()).toInt()
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val holidays = holidayRepository.getPublicHolidays(year, countryCode)
        return holidays.any { it.date == today }
    }
}
