package dev.havlicektomas.forecast.weather.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.window.core.layout.WindowWidthSizeClass
import dev.havlicektomas.forecast.core.presentation.designsystem.theme.ForecastTheme
import dev.havlicektomas.forecast.weather.presentation.components.ForecastScreenLandscape
import dev.havlicektomas.forecast.weather.presentation.components.ForecastScreenPortrait
import org.koin.androidx.compose.koinViewModel

@Composable
fun ForecastScreenRoot(
    viewModel: ForecastViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ForecastScreen(
        state = state,
        onAction = viewModel::onAction
    )
}

@Composable
fun ForecastScreen(
    state: ForecastState,
    onAction: (ForecastAction) -> Unit,
) {
    val windowClass = currentWindowAdaptiveInfo().windowSizeClass

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
    ) { innerPadding ->
        if (windowClass.windowWidthSizeClass == WindowWidthSizeClass.COMPACT) {
            ForecastScreenPortrait(
                modifier = Modifier
                    .padding(innerPadding),
                state = state,
                onAction = onAction
            )
        } else {
            ForecastScreenLandscape(
                modifier = Modifier
                    .padding(innerPadding),
                state = state,
                onAction = onAction
            )
        }
    }
}