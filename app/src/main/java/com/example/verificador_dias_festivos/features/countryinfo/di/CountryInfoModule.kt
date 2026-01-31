package com.example.verificador_dias_festivos.features.countryinfo.di

import com.example.verificador_dias_festivos.core.di.AppContainer
import com.example.verificador_dias_festivos.features.countryinfo.data.datasources.remote.HolidayRemoteDataSource
import com.example.verificador_dias_festivos.features.countryinfo.data.repositories.HolidayRepositoryImpl
import com.example.verificador_dias_festivos.features.countryinfo.domain.GetAvailableCountriesUseCase
import com.example.verificador_dias_festivos.features.countryinfo.domain.GetPublicHolidaysUseCase
import com.example.verificador_dias_festivos.features.countryinfo.domain.HolidayRepository
import com.example.verificador_dias_festivos.features.countryinfo.presentation.viewmodels.HolidayViewModel

class CountryInfoModule(appContainer: AppContainer) {

    private val remoteDataSource = HolidayRemoteDataSource(appContainer.holidayApi)

    private val repository: HolidayRepository = HolidayRepositoryImpl(remoteDataSource)

    private val getAvailableCountriesUseCase = GetAvailableCountriesUseCase(repository)
    private val getPublicHolidaysUseCase = GetPublicHolidaysUseCase(repository)

    fun provideHolidayViewModel(): HolidayViewModel {
        return HolidayViewModel(
            getAvailableCountriesUseCase = getAvailableCountriesUseCase,
            getPublicHolidaysUseCase = getPublicHolidaysUseCase
        )
    }
}