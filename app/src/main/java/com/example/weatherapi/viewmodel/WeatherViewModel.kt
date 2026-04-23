package com.example.weatherapi.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapi.model.WeatherResponse
import com.example.weatherapi.services.WeatherService
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class WeatherViewModel : ViewModel() {
    private val _weatherData = mutableStateOf<WeatherResponse?>(null)
    val weatherData: State<WeatherResponse?> = _weatherData

    private val api = Retrofit.Builder()
        .baseUrl("https://api.openweathermap.org/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(WeatherService::class.java)

    fun fetchWeather(city: String) {
        viewModelScope.launch {
            try {
                // Replace with your actual API Key
                val response = api.getWeather(city, "82d30ba999f4e70f69f8c3aa6ab61790")
                _weatherData.value = response
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}