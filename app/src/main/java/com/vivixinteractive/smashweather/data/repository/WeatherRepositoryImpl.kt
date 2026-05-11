package com.vivixinteractive.smashweather.data.repository

import com.vivixinteractive.smashweather.data.local.WeatherDao
import com.vivixinteractive.smashweather.data.local.WeatherCacheEntity
import com.vivixinteractive.smashweather.data.remote.OpenMeteoApiService
import com.vivixinteractive.smashweather.domain.model.HourlyWeather
import com.vivixinteractive.smashweather.domain.model.WeatherData
import com.vivixinteractive.smashweather.domain.repository.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val api: OpenMeteoApiService,
    private val dao: WeatherDao
) : WeatherRepository {
    override suspend fun getWeather(latitude: Double, longitude: Double): WeatherData {
        return runCatching {
            val response = api.getForecast(latitude, longitude)
            val hourly = response.hourly.time.take(24).indices.map { i ->
                HourlyWeather(
                    time = response.hourly.time[i].takeLast(5),
                    temperature = response.hourly.temperature_2m[i],
                    rainProbability = response.hourly.precipitation_probability[i],
                    precipitationMm = response.hourly.precipitation[i]
                )
            }
            val data = WeatherData(
                temperature = response.current.temperature_2m,
                feelsLike = response.current.apparent_temperature,
                nowRainProbability = response.current.precipitation_probability ?: 0,
                hourly = hourly,
                next24hPrecipitation = hourly.map { it.precipitationMm },
                uvMax = response.daily.uv_index_max.firstOrNull() ?: 0.0,
                sunrise = response.daily.sunrise.firstOrNull().orEmpty(),
                sunset = response.daily.sunset.firstOrNull().orEmpty()
            )
            dao.upsert(
                WeatherCacheEntity(
                    temperature = data.temperature,
                    feelsLike = data.feelsLike,
                    rainProbability = data.nowRainProbability,
                    rawHourlyJson = data.hourly.joinToString(";") { "${it.time},${it.temperature},${it.rainProbability},${it.precipitationMm}" },
                    rawPrecipJson = data.next24hPrecipitation.joinToString(","),
                    uvMax = data.uvMax,
                    sunrise = data.sunrise,
                    sunset = data.sunset
                )
            )
            data
        }.getOrElse {
            dao.getCached()?.let { cache ->
                val hourly = cache.rawHourlyJson.split(';').filter { it.isNotBlank() }.map { row ->
                    val parts = row.split(',')
                    HourlyWeather(parts[0], parts[1].toDouble(), parts[2].toInt(), parts[3].toDouble())
                }
                WeatherData(
                    temperature = cache.temperature,
                    feelsLike = cache.feelsLike,
                    nowRainProbability = cache.rainProbability,
                    hourly = hourly,
                    next24hPrecipitation = cache.rawPrecipJson.split(',').filter { it.isNotBlank() }.map { it.toDouble() },
                    uvMax = cache.uvMax,
                    sunrise = cache.sunrise,
                    sunset = cache.sunset
                )
            } ?: throw it
        }
    }
}
