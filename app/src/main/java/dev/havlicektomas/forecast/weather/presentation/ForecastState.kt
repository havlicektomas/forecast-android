package dev.havlicektomas.forecast.weather.presentation

import dev.havlicektomas.forecast.core.presentation.util.UiText
import dev.havlicektomas.forecast.weather.domain.DateForecast
import dev.havlicektomas.forecast.weather.domain.ForecastData
import dev.havlicektomas.forecast.weather.domain.ForecastLocation
import java.time.LocalDate

data class ForecastState(
    val location: ForecastLocation = predefinedLocations.first(),
    val date: LocalDate = LocalDate.now().plusDays(1),
    val isLoading: Boolean = false,
    val error: UiText? = null,
    val forecast: ForecastData? = null
) {
    fun getDateForecast(): DateForecast? {
        return forecast?.data?.first { it.date == date }
    }

    companion object {
        val predefinedLocations = listOf(
            ForecastLocation(
                name = "Brno",
                latitude = 49.1951,
                longitude = 16.6068
            ),
            ForecastLocation(
                name = "Tokio",
                latitude = 35.6764,
                longitude = 139.65
            )
        )
    }
}
