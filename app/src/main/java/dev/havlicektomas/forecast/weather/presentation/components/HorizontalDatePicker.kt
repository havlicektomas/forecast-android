package dev.havlicektomas.forecast.weather.presentation.components

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import java.time.LocalDate
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.clickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import dev.havlicektomas.forecast.core.presentation.designsystem.theme.ForecastTheme
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

data class DatePickerItem(
    val date: LocalDate, // The actual date
    val dayOfWeek: String, // e.g., "Mon"
    val dayOfMonth: String // e.g., "18"
)

@Composable
fun HorizontalDatePicker(
    modifier: Modifier = Modifier,
    initialDate: LocalDate = LocalDate.now(),
    onDateSelected: (LocalDate) -> Unit,
    visibleItems: Int = 7 // Number of dates to generate around the initialDate
) {
    var selectedDate by remember { mutableStateOf(initialDate) }

    // Generate a list of dates to display
    val dateItems = remember(initialDate, visibleItems) {
        val formatterDayOfMonth = DateTimeFormatter.ofPattern("d", Locale.getDefault()) // e.g., "18"
        val startDate = initialDate
        List(visibleItems) { i ->
            val date = startDate.plusDays(i.toLong())
            DatePickerItem(
                date = date,
                dayOfWeek = date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault()),
                dayOfMonth = date.format(formatterDayOfMonth)
            )
        }
    }

    val lazyListState = rememberLazyListState()

    // Scroll to the initially selected date (approximate)
    LaunchedEffect(dateItems, selectedDate) {
        val selectedIndex = dateItems.indexOfFirst { it.date == selectedDate }
        if (selectedIndex != -1) {
            // Center the selected item
            lazyListState.animateScrollToItem(
                index = selectedIndex,
                scrollOffset = - ( (72.dp.value * 2) - 8.dp.value ).toInt()
            ) // Adjust this offset
        }
    }

    LazyRow(
        modifier = modifier.fillMaxWidth(),
        state = lazyListState,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(dateItems, key = { it.date.toEpochDay() }) { item ->
            DateItemView(
                dateItem = item,
                isSelected = item.date == selectedDate,
                onDateClick = {
                    selectedDate = it
                    onDateSelected(it)
                }
            )
        }
    }
}

@Composable
fun DateItemView(
    dateItem: DatePickerItem,
    isSelected: Boolean,
    onDateClick: (LocalDate) -> Unit
) {
    val scale = if (isSelected) 1.15f else 1.0f // Make selected item slightly bigger
    val fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
    val textColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface

    Surface( // Using Surface for better click effect and potential background changes
        modifier = Modifier
            .scale(scale)
            .width(72.dp) // Fixed width for each item
            .clickable { onDateClick(dateItem.date) }
            .padding(vertical = 8.dp),
        shape = MaterialTheme.shapes.medium,
        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f) else Color.Transparent
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = dateItem.dayOfWeek,
                fontSize = 14.sp,
                fontWeight = fontWeight,
                color = textColor.copy(alpha = if (isSelected) 1f else 0.7f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = dateItem.dayOfMonth,
                fontSize = 20.sp,
                fontWeight = fontWeight,
                color = textColor
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HorizontalDatePickerPreview() {
    ForecastTheme {
        HorizontalDatePicker(
            initialDate = LocalDate.now(),
            onDateSelected = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 300)
@Composable
fun HorizontalDatePickerPreview_Narrow() {
    ForecastTheme {
        HorizontalDatePicker(
            initialDate = LocalDate.of(2023, 12, 25), // Christmas
            onDateSelected = {},
            visibleItems = 5
        )
    }
}
