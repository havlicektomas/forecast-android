package dev.havlicektomas.forecast.weather.data

import dev.havlicektomas.forecast.weather.domain.DateForecast
import dev.havlicektomas.forecast.weather.domain.ForecastData
import java.time.LocalDate
import java.time.format.DateTimeFormatter

fun ForecastResponse.toDomain(): ForecastData {

    val timeAndTemperatures = hourlyValues.time.zip(hourlyValues.temperature)
    val localDateAndTemperatures = timeAndTemperatures
        .sortedBy { it.first }
        .map {
            Pair(parseDate(it.first), it.second)
        }
    val dateForecasts = getListOfForecasts(localDateAndTemperatures)

    return ForecastData(
        temperatureUnit = hourlyUnits.temperatureUnit,
        data = dateForecasts
    )

}

private fun getListOfForecasts(data: List<Pair<LocalDate, Double>>): List<DateForecast> {
    if (data.isEmpty()) {
        return emptyList()
    }

    return data
            .groupBy { it.first } // Group by LocalDate (the day)
            .flatMap { (_, entries) ->
                if (entries.isEmpty()) {
                    emptyList()
                } else {
                    val minEntry = entries.minByOrNull { it.second }
                    val maxEntry = entries.maxByOrNull { it.second }
                    listOfNotNull(
                        DateForecast(
                            date = entries.first().first,
                            minTemperature = minEntry?.second ?: 0.0,
                            maxTemperature = maxEntry?.second ?: 0.0
                        )
                    ).distinct()
                }
            }
}

private fun parseDate(dateTimeString: String): LocalDate {
    val datePart = dateTimeString.substringBefore('T') // "2025-08-10"
    val formatter = DateTimeFormatter.ISO_LOCAL_DATE
    return LocalDate.parse(datePart, formatter)
}