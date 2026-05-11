package com.vivixinteractive.smashweather.ui.screens

import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.vivixinteractive.smashweather.ui.viewmodel.WeatherViewModel

@Composable
fun SmashWeatherHome(viewModel: WeatherViewModel) {
    val state by viewModel.state.collectAsState()
    val gradient = Brush.verticalGradient(listOf(Color(0xFF69A7FF), Color(0xFF0A1B3D)))
    Column(
        modifier = Modifier.fillMaxSize().background(gradient).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        state?.let { weather ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("Meteo attuale: ${weather.temperature}°C")
                    Text("Percepita: ${weather.feelsLike}°C")
                    Text("Prob. pioggia ora: ${weather.nowRainProbability}%")
                }
            }
            Row(Modifier.horizontalScroll(rememberScrollState())) {
                weather.hourly.forEach {
                    Card(modifier = Modifier.width(100.dp).padding(4.dp)) {
                        Column(Modifier.padding(8.dp)) {
                            Text(it.time)
                            Text("${it.temperature}°")
                            Text("☔ ${it.rainProbability}%")
                        }
                    }
                }
            }
            Card(Modifier.fillMaxWidth().height(160.dp)) {
                Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                    val bars = weather.next24hPrecipitation
                    val max = (bars.maxOrNull() ?: 1.0).toFloat().coerceAtLeast(1f)
                    val barWidth = size.width / bars.size
                    bars.forEachIndexed { i, value ->
                        val h = (value.toFloat() / max) * size.height
                        drawLine(
                            color = Color(0xFF2176FF),
                            start = Offset(i * barWidth + barWidth / 2, size.height),
                            end = Offset(i * barWidth + barWidth / 2, size.height - h),
                            strokeWidth = barWidth * 0.7f
                        )
                    }
                }
            }
            Text("Radar precipitazioni")
            val context = LocalContext.current
            AndroidView(
                factory = {
                    WebView(context).apply {
                        webViewClient = WebViewClient()
                        settings.javaScriptEnabled = true
                        loadUrl("https://www.rainviewer.com/map.html")
                    }
                },
                modifier = Modifier.fillMaxWidth().height(240.dp)
            )
        } ?: Text("Caricamento...")
    }
}
