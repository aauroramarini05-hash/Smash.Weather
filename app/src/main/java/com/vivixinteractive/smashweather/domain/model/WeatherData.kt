package com.vivixinteractive.smashweather.domain.model

data class WeatherData(
    val temperature: Double,
    val feelsLike: Double,
    val nowRainProbability: Int,
    val hourly: List<HourlyWeather>,
    val next24hPrecipitation: List<Double>,
    val uvMax: Double,
    val sunrise: String,
    val sunset: String
)

data class HourlyWeather(
    val time: String,
    val temperature: Double,
    val rainProbability: Int,
    val precipitationMm: Double
)
