package com.vivixinteractive.smashweather.domain.usecase

import com.vivixinteractive.smashweather.domain.repository.WeatherRepository
import javax.inject.Inject

class GetWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(lat: Double, lon: Double) = repository.getWeather(lat, lon)
}
