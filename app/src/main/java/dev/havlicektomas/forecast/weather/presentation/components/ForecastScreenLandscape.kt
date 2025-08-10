package dev.havlicektomas.forecast.weather.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.havlicektomas.forecast.R
import dev.havlicektomas.forecast.core.presentation.designsystem.theme.DarkBlue
import dev.havlicektomas.forecast.core.presentation.designsystem.theme.DarkOrange
import dev.havlicektomas.forecast.core.presentation.designsystem.theme.ForecastTheme
import dev.havlicektomas.forecast.core.presentation.designsystem.theme.LightBlue
import dev.havlicektomas.forecast.core.presentation.designsystem.theme.LightOrange
import dev.havlicektomas.forecast.weather.domain.DateForecast
import dev.havlicektomas.forecast.weather.domain.ForecastData
import dev.havlicektomas.forecast.weather.domain.ForecastLocation
import dev.havlicektomas.forecast.weather.presentation.ForecastAction
import dev.havlicektomas.forecast.weather.presentation.ForecastState
import timber.log.Timber
import java.time.LocalDate
import kotlin.math.roundToInt

@Composable
fun ForecastScreenLandscape(
    modifier: Modifier = Modifier,
    state: ForecastState,
    onAction: (ForecastAction) -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .weight(1f)
        ) {
            HorizontalDatePicker(
                modifier = Modifier.padding(vertical = 16.dp),
                onDateSelected = { selectedLocalDate ->
                    Timber.d( "DatePicker - Selected date: $selectedLocalDate")
                    onAction(ForecastAction.OnDateSelected(selectedLocalDate))
                },
            )
            Spacer(modifier = Modifier.weight(1f))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 36.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                LocationSegmentedButton(
                    location1 = ForecastState.predefinedLocations[0],
                    location2 = ForecastState.predefinedLocations[1],
                    selectedLocation = state.location,
                    onLocationSelected = {
                        onAction(ForecastAction.OnLocationSelected(it))
                    },
                    modifier = Modifier.fillMaxWidth(0.9f)
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .weight(1f)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (!state.isLoading && state.error == null) {
                    TemperatureBox(
                        modifier = Modifier
                            .weight(1f),
                        temperatureValue = state.getDateForecast()?.minTemperature?.roundToInt().toString(),
                        temperatureUnit = state.forecast?.temperatureUnit ?: "",
                        label = stringResource(R.string.temperature_min),
                        boxBackgroundColor = LightBlue,
                        contentColor = DarkBlue,
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    TemperatureBox(
                        modifier = Modifier
                            .weight(1f),
                        temperatureValue = state.getDateForecast()?.maxTemperature?.roundToInt().toString(),
                        temperatureUnit = state.forecast?.temperatureUnit ?: "",
                        label = stringResource(R.string.temperature_max),
                        boxBackgroundColor = LightOrange,
                        contentColor = DarkOrange,
                    )
                }
                if (!state.isLoading && state.error != null) {
                    Text(
                        text = state.error.asString(),
                        fontSize = 18.sp
                    )
                }
                if (state.isLoading) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}

@PreviewScreenSizes
@Composable
private fun ForecastScreenLandscapePreview() {
    ForecastTheme {
        ForecastScreenLandscape(
            state = ForecastState(
                location = ForecastLocation("Brno", 15.0, 32.0),
                date = LocalDate.now().plusDays(1),
                isLoading = false,
                forecast = ForecastData(
                    temperatureUnit = "°C",
                    data = listOf(
                        DateForecast(
                            date = LocalDate.now().plusDays(1),
                            maxTemperature = 25.0,
                            minTemperature = 15.0
                        )
                    )
                )
            ),
            onAction = {}
        )
    }
}