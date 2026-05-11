package com.vivixinteractive.smashweather.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vivixinteractive.smashweather.domain.model.WeatherData
import com.vivixinteractive.smashweather.domain.usecase.GetWeatherUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val getWeatherUseCase: GetWeatherUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<WeatherData?>(null)
    val state: StateFlow<WeatherData?> = _state

    init { load(45.4642, 9.19) }

    fun load(lat: Double, lon: Double) {
        viewModelScope.launch {
            _state.value = getWeatherUseCase(lat, lon)
        }
    }
}
