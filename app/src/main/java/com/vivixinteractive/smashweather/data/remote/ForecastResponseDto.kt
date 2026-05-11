package com.vivixinteractive.smashweather.data.remote

data class ForecastResponseDto(
    val current: CurrentDto,
    val hourly: HourlyDto,
    val daily: DailyDto
)

data class CurrentDto(
    val temperature_2m: Double,
    val apparent_temperature: Double,
    val precipitation_probability: Int?
)

data class HourlyDto(
    val time: List<String>,
    val precipitation: List<Double>,
    val precipitation_probability: List<Int>,
    val temperature_2m: List<Double>
)

data class DailyDto(
    val uv_index_max: List<Double>,
    val sunrise: List<String>,
    val sunset: List<String>
)
