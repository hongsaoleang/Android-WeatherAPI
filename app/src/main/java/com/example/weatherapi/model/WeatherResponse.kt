package com.example.weatherapi.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    val name: String, // City name
    val main: MainData,
    val weather: List<WeatherDescription>
)

data class MainData(
    val temp: Double,
    val humidity: Int
)

data class WeatherDescription(
    val description: String,
    val icon: String
)