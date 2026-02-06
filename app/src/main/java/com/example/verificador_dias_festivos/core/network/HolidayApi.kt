package com.example.verificador_dias_festivos.core.network

import com.example.verificador_dias_festivos.features.holidayinfo.data.datasources.remote.model.HolidayDto
import retrofit2.http.GET
import retrofit2.http.Path

interface HolidayApi {
    @GET("PublicHolidays/{year}/{countryCode}")
    suspend fun getPublicHolidays(
        @Path("year") year: Int,
        @Path("countryCode") countryCode: String
    ): List<HolidayDto>

    @GET("NextPublicHolidays/{countryCode}")
    suspend fun getNextPublicHolidays(
        @Path("countryCode") countryCode: String
    ): List<HolidayDto>
}
