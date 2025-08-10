package dev.havlicektomas.forecast.weather.presentation

import dev.havlicektomas.forecast.weather.domain.ForecastLocation
import java.time.LocalDate

sealed interface ForecastAction {
    data class OnLocationSelected(val location: ForecastLocation): ForecastAction
    data class OnDateSelected(val date: LocalDate): ForecastAction
}