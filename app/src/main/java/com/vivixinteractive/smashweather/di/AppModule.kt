package com.vivixinteractive.smashweather.di

import android.content.Context
import androidx.room.Room
import com.vivixinteractive.smashweather.data.local.WeatherDao
import com.vivixinteractive.smashweather.data.local.WeatherDatabase
import com.vivixinteractive.smashweather.data.remote.OpenMeteoApiService
import com.vivixinteractive.smashweather.data.repository.WeatherRepositoryImpl
import com.vivixinteractive.smashweather.domain.repository.WeatherRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides @Singleton
    fun provideApi(): OpenMeteoApiService = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .addConverterFactory(MoshiConverterFactory.create())
        .build()
        .create(OpenMeteoApiService::class.java)

    @Provides @Singleton
    fun provideDb(@ApplicationContext context: Context): WeatherDatabase =
        Room.databaseBuilder(context, WeatherDatabase::class.java, "weather.db").build()

    @Provides
    fun provideDao(db: WeatherDatabase): WeatherDao = db.weatherDao()

    @Provides @Singleton
    fun provideRepo(api: OpenMeteoApiService, dao: WeatherDao): WeatherRepository =
        WeatherRepositoryImpl(api, dao)
}
