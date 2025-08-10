package dev.havlicektomas.forecast.weather.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.havlicektomas.forecast.core.presentation.designsystem.theme.DarkBlue
import dev.havlicektomas.forecast.core.presentation.designsystem.theme.DarkOrange
import dev.havlicektomas.forecast.core.presentation.designsystem.theme.LightBlue
import dev.havlicektomas.forecast.core.presentation.designsystem.theme.LightOrange

@Composable
fun TemperatureBox(
    modifier: Modifier = Modifier,
    temperatureValue: String,
    temperatureUnit: String,
    label: String,
    valueFontSize: TextUnit = 48.sp,
    unitFontSize: TextUnit = 20.sp,
    labelFontSize: TextUnit = 20.sp,
    boxBackgroundColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    contentColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    minWidth: Dp = 100.dp,
    cornerRadius: Dp = 8.dp
) {
    Surface(
        modifier = modifier
            .widthIn(min = minWidth),
        shape = MaterialTheme.shapes.medium.copy(all = androidx.compose.foundation.shape.CornerSize(cornerRadius)), // Or use RoundedCornerShape(cornerRadius)
        color = boxBackgroundColor,
        contentColor = contentColor,
        shadowElevation = 2.dp // Optional: add some elevation
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Temperature Value and Unit
            Row(
                verticalAlignment = Alignment.Top // Align unit to the top of the value
            ) {
                Text(
                    text = temperatureValue,
                    fontSize = valueFontSize,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = temperatureUnit,
                    fontSize = unitFontSize,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(start = 2.dp, top = (valueFontSize.value * 0.15f).dp) // Adjust padding for alignment
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Label
            Text(
                text = label,
                fontSize = labelFontSize,
                textAlign = TextAlign.Center,
                color = contentColor.copy(alpha = 0.8f) // Slightly less prominent label
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TemperatureBoxMaxPreview() {
    MaterialTheme {
        TemperatureBox(
            modifier = Modifier.padding(16.dp),
            temperatureValue = "25",
            temperatureUnit = "°C",
            label = "Max",
            boxBackgroundColor = LightOrange,
            contentColor = DarkOrange,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TemperatureBoxMinPreview() {
    MaterialTheme {
        TemperatureBox(
            modifier = Modifier.padding(16.dp),
            temperatureValue = "15",
            temperatureUnit = "°C",
            label = "Min",
            boxBackgroundColor = LightBlue,
            contentColor = DarkBlue,
        )
    }
}
