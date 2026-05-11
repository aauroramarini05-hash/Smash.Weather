package com.vivixinteractive.smashweather

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.vivixinteractive.smashweather.ui.screens.SmashWeatherHome
import com.vivixinteractive.smashweather.ui.theme.SmashWeatherTheme
import com.vivixinteractive.smashweather.ui.viewmodel.WeatherViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmashWeatherTheme {
                Surface(modifier = Modifier) {
                    SmashWeatherHome(viewModel = hiltViewModel<WeatherViewModel>())
                }
            }
        }
    }
}
