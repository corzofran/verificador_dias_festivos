package com.example.verificador_dias_festivos.features.countryinfo.data.repositories

import com.example.verificador_dias_festivos.features.countryinfo.data.datasources.remote.HolidayRemoteDataSource
import com.example.verificador_dias_festivos.features.countryinfo.data.datasources.remote.mapper.toDomain
import com.example.verificador_dias_festivos.features.countryinfo.domain.Country
import com.example.verificador_dias_festivos.features.countryinfo.domain.Holiday
import com.example.verificador_dias_festivos.features.countryinfo.domain.HolidayRepository

class HolidayRepositoryImpl(
    private val remoteDataSource: HolidayRemoteDataSource
) : HolidayRepository {

    override suspend fun getAvailableCountries(): Result<List<Country>> {
        return try {
            val countries = remoteDataSource.getAvailableCountries().toDomain()
            Result.success(countries)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPublicHolidays(year: Int, countryCode: String): Result<List<Holiday>> {
        return try {
            val holidays = remoteDataSource.getPublicHolidays(year, countryCode).toDomain()
            Result.success(holidays)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getNextPublicHolidays(countryCode: String): Result<List<Holiday>> {
        return try {
            val holidays = remoteDataSource.getNextPublicHolidays(countryCode).toDomain()
            Result.success(holidays)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}