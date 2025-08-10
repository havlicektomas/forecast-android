package dev.havlicektomas.forecast.weather.domain

import java.time.LocalDate

data class ForecastData(
    val data: List<DateForecast>,
    val temperatureUnit: String,
)

data class DateForecast(
    val date: LocalDate,
    val maxTemperature: Double,
    val minTemperature: Double
)