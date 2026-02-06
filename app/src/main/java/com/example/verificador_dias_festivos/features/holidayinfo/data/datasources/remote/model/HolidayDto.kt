package com.example.verificador_dias_festivos.features.holidayinfo.data.datasources.remote.model

import com.google.gson.annotations.SerializedName

data class HolidayDto(
    @SerializedName("date") val date: String,
    @SerializedName("localName") val localName: String,
    @SerializedName("name") val name: String,
    @SerializedName("countryCode") val countryCode: String
)
