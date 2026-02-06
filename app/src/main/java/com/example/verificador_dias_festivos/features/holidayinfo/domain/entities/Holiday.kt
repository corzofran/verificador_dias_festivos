package com.example.verificador_dias_festivos.features.holidayinfo.domain.entities

data class Holiday(
    val date: String,
    val localName: String,
    val name: String,
    val countryCode: String
)
