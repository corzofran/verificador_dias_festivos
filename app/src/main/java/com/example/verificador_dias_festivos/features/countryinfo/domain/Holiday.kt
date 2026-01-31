package com.example.verificador_dias_festivos.features.countryinfo.domain

data class Holiday(
    val date: String,
    val localName: String,
    val name: String,
    val countryCode: String,
    val isGlobal: Boolean,
    val types: List<String>
)