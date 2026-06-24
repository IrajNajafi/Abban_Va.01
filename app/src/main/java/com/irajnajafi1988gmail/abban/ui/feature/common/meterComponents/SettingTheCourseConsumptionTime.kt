package com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents

import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

// =====================
// Parent Component
// =====================
@Composable
fun SettingTheCourseConsumptionTime(
    title: String
) {

    // ---------------------
    // State (فعلاً local، بعداً ViewModel)
    // ---------------------
    var dayNumber by remember { mutableStateOf(1) }
    var monthNumber by remember { mutableStateOf(1) }
    var yearNumber by remember { mutableStateOf(1405) }

    var dayNumberEnd by remember { mutableStateOf(1) }
    var monthNumberEnd by remember { mutableStateOf(1) }
    var yearNumberEnd by remember { mutableStateOf(1404) }
    val context = LocalContext.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val containerColorSetting by animateColorAsState(
        targetValue = if (isPressed)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.secondaryContainer,
        label = ""
    )

    val maxDay = 31
    val maxMonth = 12
    val minYear = 1300

    val maxDayEnd = 31
    val maxMonthEnd = 12
    val minYearEnd = 1300

    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {

        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            ItemsSettingTheCourseConsumptionTime(
                title = "تاریخ شروع دوره مصرف",

                day = dayNumber,
                month = monthNumber,
                year = yearNumber,

                onDayIncrease = {
                    if (dayNumber < maxDay) dayNumber++
                },
                onDayDecrease = {
                    if (dayNumber > 1) dayNumber--
                },

                onMonthIncrease = {
                    if (monthNumber < maxMonth) monthNumber++
                },
                onMonthDecrease = {
                    if (monthNumber > 1) monthNumber--
                },

                onYearIncrease = {
                    yearNumber++
                },
                onYearDecrease = {
                    if (yearNumber > minYear) yearNumber--
                }
            )

            Spacer(Modifier.height(16.dp))

            ItemsSettingTheCourseConsumptionTime(
                title = "تاریخ پایان دوره مصرف",

                day = dayNumberEnd,
                month = monthNumberEnd,
                year = yearNumberEnd,

                onDayIncrease = {
                    if (dayNumberEnd < maxDayEnd) dayNumberEnd++
                },
                onDayDecrease = {
                    if (dayNumberEnd > 1) dayNumberEnd--
                },

                onMonthIncrease = {
                    if (monthNumberEnd < maxMonthEnd) monthNumberEnd++
                },
                onMonthDecrease = {
                    if (monthNumberEnd > 1) monthNumberEnd--
                },

                onYearIncrease = {
                    yearNumberEnd++
                },
                onYearDecrease = {
                    if (yearNumberEnd > minYearEnd) yearNumberEnd--
                }
            )

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {

                    Toast.makeText(
                        context,
                        "تنظیمات انجام شد",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                interactionSource = interactionSource,
                colors = ButtonDefaults.buttonColors(
                    containerColor = containerColorSetting,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                ),
                shape = MaterialTheme.shapes.small
            ) {
                Text("تنظیم زمان مصرف")
            }



        }
    }
}
@Composable
fun ItemsSettingTheCourseConsumptionTime(
    title: String,
    day: Int,
    month: Int,
    year: Int,

    onDayIncrease: () -> Unit,
    onDayDecrease: () -> Unit,

    onMonthIncrease: () -> Unit,
    onMonthDecrease: () -> Unit,

    onYearIncrease: () -> Unit,
    onYearDecrease: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(end = 8.dp)
        )

        DateItem(
            value = day,
            unit = "روز",
            onIncrease = onDayIncrease,
            onDecrease = onDayDecrease
        )

        DateItem(
            value = month,
            unit = "ماه",
            onIncrease = onMonthIncrease,
            onDecrease = onMonthDecrease
        )

        DateItem(
            value = year,
            unit = "سال",
            onIncrease = onYearIncrease,
            onDecrease = onYearDecrease
        )
    }
}
@Composable
fun DateItem(
    value: Int,
    unit: String,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {

    Box(
        modifier = Modifier
            .border(
                width = 2.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = MaterialTheme.shapes.medium
            )
            .padding(horizontal = 6.dp, vertical = 4.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                modifier = Modifier.size(28.dp),
                onClick = onIncrease
            ) {
                Text("▲")
            }

            Text(
                text = "$value $unit",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(horizontal = 6.dp)
            )

            IconButton(
                modifier = Modifier.size(28.dp),
                onClick = onDecrease
            ) {
                Text("▼")
            }
        }
    }
}