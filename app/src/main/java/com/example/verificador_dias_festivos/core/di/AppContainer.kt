package com.example.verificador_dias_festivos.core.di

import android.content.Context
import com.example.verificador_dias_festivos.core.network.HolidayApi
import com.example.verificador_dias_festivos.features.holidayinfo.data.repositories.HolidayRepositoryImpl
import com.example.verificador_dias_festivos.features.holidayinfo.domain.repositories.HolidayRepository
import com.example.verificador_dias_festivos.features.holidayinfo.domain.usecases.CheckIfTodayIsHolidayUseCase
import com.example.verificador_dias_festivos.features.holidayinfo.domain.usecases.GetNextPublicHolidaysUseCase
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://date.nager.at/api/v3/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val holidayApi: HolidayApi =
        retrofit.create(HolidayApi::class.java)

    val holidayRepository: HolidayRepository =
        HolidayRepositoryImpl(holidayApi)

    val getNextPublicHolidaysUseCase = GetNextPublicHolidaysUseCase(holidayRepository)
    val checkIfTodayIsHolidayUseCase = CheckIfTodayIsHolidayUseCase(holidayRepository)
}
