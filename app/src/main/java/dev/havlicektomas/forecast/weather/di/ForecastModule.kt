package dev.havlicektomas.forecast.weather.di

import dev.havlicektomas.forecast.weather.data.WeatherRepositoryImpl
import dev.havlicektomas.forecast.weather.domain.WeatherRepository
import dev.havlicektomas.forecast.weather.presentation.ForecastViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val forecastModule = module {
    singleOf(::WeatherRepositoryImpl).bind<WeatherRepository>()
    viewModelOf(::ForecastViewModel)
}