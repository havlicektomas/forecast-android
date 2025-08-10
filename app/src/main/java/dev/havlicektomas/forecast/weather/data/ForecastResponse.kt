package dev.havlicektomas.forecast.weather.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ForecastResponse(
    @SerialName("hourly_units")
    val hourlyUnits: HourlyUnits,
    @SerialName("hourly")
    val hourlyValues: HourlyValues,
)

@Serializable
data class HourlyUnits(
    @SerialName("temperature_2m")
    val temperatureUnit: String,
)

@Serializable
data class HourlyValues(
    @SerialName("time")
    val time: List<String>,
    @SerialName("temperature_2m")
    val temperature: List<Double>,
)
