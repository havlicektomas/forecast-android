package dev.havlicektomas.forecast.weather.data

import dev.havlicektomas.forecast.core.data.networking.get
import dev.havlicektomas.forecast.core.domain.DataError
import dev.havlicektomas.forecast.core.domain.Result
import dev.havlicektomas.forecast.weather.domain.ForecastData
import dev.havlicektomas.forecast.weather.domain.WeatherRepository
import io.ktor.client.HttpClient

class WeatherRepositoryImpl(
    val httpClient: HttpClient
): WeatherRepository {

    override suspend fun fetchForecast(
        lat: Double,
        long: Double
    ): Result<ForecastData, DataError.Network> {
        val result = httpClient.get<ForecastResponse>(
            route = "/v1/forecast",
            queryParameters = mapOf(
                "latitude" to lat,
                "longitude" to long,
                "hourly" to "temperature_2m"
            )
        )
        if(result is Result.Success) {
            val forecastData = result.data.toDomain()
            return Result.Success(forecastData)
        }
        return result as Result.Error<DataError.Network>
    }
}