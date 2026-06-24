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
import androidx.compose.foundation.layout.width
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

@Composable
fun AdjustingTheFlowCoefficient(
    title: String
) {


    var coefficients by remember {
        mutableStateOf(listOf(1, 1, 1, 1, 1))
    }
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
            Text(title)


            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center

            ) {


                Row(
                    modifier = Modifier
                        .padding(8.dp)
                        .horizontalScroll(rememberScrollState()),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    coefficients.forEachIndexed { index, value ->

                        ItemFlow(
                            coefficient = "ضریب : ${index + 1}",
                            value = value,
                            onValueChange = { newValue ->

                                coefficients = coefficients.toMutableList().apply {
                                    this[index] = newValue
                                }

                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                ButtonItem(coefficients)
            }
        }
    }
}

@Composable
fun ItemFlow(
    coefficient: String,
    value: Int,
    onValueChange: (Int) -> Unit
) {

    Column(
        modifier = Modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(coefficient)

        Box(
            modifier = Modifier.border(
                width = 3.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = MaterialTheme.shapes.large
            )
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                IconButton(
                    onClick = {
                        if (value < 100) {
                            onValueChange(value + 1)
                        }
                    }
                ) {
                    Text("▲")
                }

                Text(
                    text = "$value",
                    style = MaterialTheme.typography.titleMedium
                )

                IconButton(
                    onClick = {
                        if (value > 1) {
                            onValueChange(value - 1)
                        }
                    }
                ) {
                    Text("▼")
                }
            }
        }
    }
}

@Composable
fun ButtonItem(
    coefficients: List<Int>
) {

    val context = LocalContext.current

    val receive = remember { MutableInteractionSource() }
    val setting = remember { MutableInteractionSource() }

    val isPressed by setting.collectIsPressedAsState()

    val containerColorReceive by animateColorAsState(
        targetValue = if (isPressed)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.secondaryContainer,
        label = ""
    )

    val containerColorSetting by animateColorAsState(
        targetValue = if (isPressed)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.secondaryContainer,
        label = ""
    )

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        Button(
            onClick = {

                Toast.makeText(
                    context,
                    """
                    ضریب1 : ${coefficients[0]}
                    ضریب2 : ${coefficients[1]}
                    ضریب3 : ${coefficients[2]}
                    ضریب4 : ${coefficients[3]}
                    ضریب5 : ${coefficients[4]}
                    """.trimIndent(),
                    Toast.LENGTH_LONG
                ).show()

            },
            interactionSource = setting,
            colors = ButtonDefaults.buttonColors(
                containerColor = containerColorSetting,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            shape = MaterialTheme.shapes.small
        ) {
            Text("تنظیم ضریب دبی")
        }

        Spacer(Modifier.width(20.dp))

        Button(
            onClick = {

                Toast.makeText(
                    context,
                    coefficients.joinToString(
                        separator = " | "
                    ) { it.toString() },
                    Toast.LENGTH_LONG
                ).show()

            },
            interactionSource = receive,
            colors = ButtonDefaults.buttonColors(
                containerColor = containerColorReceive,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            shape = MaterialTheme.shapes.small
        ) {
            Text("خواندن ضریب دبی")
        }
    }
}