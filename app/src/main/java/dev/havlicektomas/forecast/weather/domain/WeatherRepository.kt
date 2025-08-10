package dev.havlicektomas.forecast.weather.domain

import dev.havlicektomas.forecast.core.domain.DataError
import dev.havlicektomas.forecast.core.domain.Result

interface WeatherRepository {
    suspend fun fetchForecast(lat: Double, long: Double): Result<ForecastData, DataError.Network>
}