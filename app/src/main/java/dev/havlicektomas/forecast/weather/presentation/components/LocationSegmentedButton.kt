package dev.havlicektomas.forecast.weather.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.havlicektomas.forecast.weather.domain.ForecastLocation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationSegmentedButton(
    location1: ForecastLocation,
    location2: ForecastLocation,
    selectedLocation: ForecastLocation,
    onLocationSelected: (ForecastLocation) -> Unit,
    modifier: Modifier = Modifier
) {
    val options = listOf(location1, location2)

    SingleChoiceSegmentedButtonRow(
        modifier = modifier
    ) {
        options.forEachIndexed { index, option ->
            SegmentedButton(
                modifier = Modifier.height(48.dp),
                selected = option.name == selectedLocation.name,
                onClick = { onLocationSelected(option) },
                border = SegmentedButtonDefaults.borderStroke(
                    color = Color.Transparent,
                    width = 0.dp
                ),
                shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = options.size,
                    baseShape = RoundedCornerShape(8.dp)
                ),
                label = {
                    Text(
                        text = option.name,
                        fontSize = 18.sp
                    )
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun LocationSegmentedButtonPreview() {
    MaterialTheme {
        LocationSegmentedButton(
            location1 = ForecastLocation("Brno", 15.0, 32.0),
            location2 = ForecastLocation("Tokio", 15.0, 32.0),
            selectedLocation = ForecastLocation("Brno", 15.0, 32.0),
            onLocationSelected = {},
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp)
        )
    }
}
