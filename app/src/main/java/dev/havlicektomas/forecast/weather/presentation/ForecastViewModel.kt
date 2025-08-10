package dev.havlicektomas.forecast.weather.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.havlicektomas.forecast.core.domain.Result
import dev.havlicektomas.forecast.core.presentation.util.UiText
import dev.havlicektomas.forecast.weather.domain.ForecastLocation
import dev.havlicektomas.forecast.weather.domain.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber

class ForecastViewModel(
    private val weatherRepository: WeatherRepository
): ViewModel() {

    private val _state = MutableStateFlow(ForecastState())
    val state = _state.asStateFlow()

    init {
        fetchForecastForSelectedLocation(
            state.value.location
        )
    }

    fun onAction(action: ForecastAction) {
        when(action) {
            is ForecastAction.OnLocationSelected -> {
                fetchForecastForSelectedLocation(action.location)
            }
            is ForecastAction.OnDateSelected -> {
                _state.value = _state.value.copy(date = action.date)
            }
        }
    }

    private fun fetchForecastForSelectedLocation(location: ForecastLocation) {
        viewModelScope.launch {
            _state.value = _state.value.copy(
                isLoading = true,
            )
            val result = weatherRepository.fetchForecast(
                lat = location.latitude,
                long = location.longitude
            )
            if(result is Result.Success) {
                _state.value = _state.value.copy(
                    location = location,
                    forecast = result.data,
                    error = null,
                    isLoading = false
                )
            } else if(result is Result.Error) {
                val error = result.error
                Timber.e("fetchForecastForSelectedLocation - error: $error")
                _state.value = _state.value.copy(
                    error = UiText.Dynamic("Error fetching forecast"),
                    isLoading = false
                )
            }
        }
    }
}