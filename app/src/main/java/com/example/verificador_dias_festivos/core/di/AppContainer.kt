package com.example.verificador_dias_festivos.core.di

import com.example.verificador_dias_festivos.core.network.HolidayApi
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer {

    private val baseUrl = "https://date.nager.at/api/v3/"

    private val gson: Gson by lazy {
        GsonBuilder()
            .setLenient()
            .create()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    val holidayApi: HolidayApi by lazy {
        retrofit.create(HolidayApi::class.java)
    }
}