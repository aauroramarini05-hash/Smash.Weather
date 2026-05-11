package com.vivixinteractive.smashweather.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface OpenMeteoApiService {
    @GET("v1/forecast")
    suspend fun getForecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("models") models: String = "arome_france,icon_d2,icon_eu",
        @Query("hourly") hourly: String = "precipitation,precipitation_probability,cloud_cover,visibility,wind_speed_10m,temperature_2m",
        @Query("daily") daily: String = "uv_index_max,sunrise,sunset",
        @Query("current") current: String = "temperature_2m,apparent_temperature,precipitation_probability,weather_code"
    ): ForecastResponseDto
}
