package com.vivixinteractive.smashweather.domain.repository

import com.vivixinteractive.smashweather.domain.model.WeatherData

interface WeatherRepository {
    suspend fun getWeather(latitude: Double, longitude: Double): WeatherData
}
