package com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents

import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import java.util.Locale

@Composable
fun SettingTheInitialMeterValue(
    title: String,
    textButton1: String,
    textButton2: String
) {

    var pulseNumber by remember { mutableStateOf("") }
    var cubicMeter by remember { mutableStateOf("") }
    var creditValue by remember { mutableStateOf("") }

    val context = LocalContext.current

    val interactionSource1 = remember { MutableInteractionSource() }
    val interactionSource2 = remember { MutableInteractionSource() }

    val isPressed1 by interactionSource1.collectIsPressedAsState()
    val isPressed2 by interactionSource1.collectIsPressedAsState()

    val containerColor1 by animateColorAsState(
        targetValue = if (isPressed1)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.secondaryContainer,
        label = ""
    )
    val containerColor2 by animateColorAsState(
        targetValue = if (isPressed2)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.secondaryContainer,
        label = ""
    )

    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ================= پالس =================

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                OutlinedTextField(
                    value =pulseNumber,
                    onValueChange = {
                        if (it.matches(Regex("^\\d*\\.?\\d*$"))) {
                          pulseNumber = it
                        }
                    },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    label = {
                        Text("مقدار اولیه کنتور (پالس)")
                    }
                )

                Button(
                    onClick = {
                        Toast.makeText(
                            context,
                            "مقدار پالس تنظیم شد: $pulseNumber",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    interactionSource = interactionSource1,

                    colors = ButtonDefaults.buttonColors(
                        containerColor = containerColor1,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    ),

                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        textButton1,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ================= متر مکعب =================

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                OutlinedTextField(
                    value = cubicMeter,
                    onValueChange = {
                        if (it.matches(Regex("^\\d*\\.?\\d*$"))) {
                            cubicMeter = it
                        }
                    },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    label = {
                        Text("مقدار اولیه کنتور (متر مکعب)")
                    }
                )
                Button(
                    onClick = {
                        Toast.makeText(
                            context,
                            "مقدار متر مکعب تنظیم شد: $cubicMeter",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    interactionSource = interactionSource2,

                    colors = ButtonDefaults.buttonColors(
                        containerColor = containerColor2,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    ),

                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        textButton2,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))


// ================= مقدار اولیه کنتور =================


            Spacer(modifier = Modifier.height(16.dp))


                Text(
                    text = "مقدار اولیه کنتور (متر مکعب)",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                val regex = remember { Regex("^\\d*\\.?\\d{0,3}$") }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    tonalElevation = 2.dp
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        // ▲ افزایش مقدار
                        IconButton(
                            onClick = {
                                val current = creditValue.toDoubleOrNull() ?: 0.0

                                creditValue = String.format(
                                    Locale.US,
                                    "%.3f",
                                    current + 0.001
                                )
                            }
                        ) {
                            Text("▲")
                        }

                        // ورودی عددی
                        BasicTextField(
                            value = creditValue,
                            onValueChange = { value ->

                                if (value.isEmpty()) {
                                    creditValue = value
                                    return@BasicTextField
                                }

                                if (regex.matches(value)) {

                                    val number = value.toDoubleOrNull()

                                    if (number != null || value.endsWith(".")) {
                                        creditValue = value
                                    }
                                }
                            },
                            singleLine = false,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Decimal
                            ),
                            textStyle = MaterialTheme.typography.titleMedium.copy(
                                textAlign = TextAlign.Center
                            ),
                            modifier = Modifier.width(100.dp)
                        )

                        // ▼ کاهش مقدار
                        IconButton(
                            onClick = {
                                val current = creditValue.toDoubleOrNull() ?: 0.0

                                if (current >= 0.001) {
                                    creditValue = String.format(
                                        Locale.US,
                                        "%.3f",
                                        current - 0.001
                                    )
                                }
                            }
                        ) {
                            Text("▼")
                        }
                    }
                }
            }



        }
    }
