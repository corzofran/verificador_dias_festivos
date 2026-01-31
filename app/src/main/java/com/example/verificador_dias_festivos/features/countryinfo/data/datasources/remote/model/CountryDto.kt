package com.example.verificador_dias_festivos.features.countryinfo.data.datasources.remote.model

import com.google.gson.annotations.SerializedName

data class CountryDto(
    @SerializedName("countryCode")
    val countryCode: String,
    @SerializedName("name")
    val name: String
)