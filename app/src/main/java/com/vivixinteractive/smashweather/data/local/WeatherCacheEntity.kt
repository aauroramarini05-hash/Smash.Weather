package com.vivixinteractive.smashweather.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "weather_cache")
data class WeatherCacheEntity(
    @PrimaryKey val id: Int = 1,
    val temperature: Double,
    val feelsLike: Double,
    val rainProbability: Int,
    val rawHourlyJson: String,
    val rawPrecipJson: String,
    val uvMax: Double,
    val sunrise: String,
    val sunset: String
)
