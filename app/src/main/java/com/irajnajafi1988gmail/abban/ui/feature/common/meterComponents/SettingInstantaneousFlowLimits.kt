package com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents

import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.border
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
fun SettingInstantaneousFlowLimits(
    title: String
) {

    var maxFlow by remember { mutableStateOf(1) }
    var minFlow by remember { mutableStateOf(1) }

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
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            ItemsSettingInstantaneousFlowLimits(
                title = "حد بالای دبی لحظه ای",
                flowValue = maxFlow,
                onIncrease = {
                    if (maxFlow < 100) maxFlow++
                },
                onDecrease = {
                    if (maxFlow > 1) maxFlow--
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            ItemsSettingInstantaneousFlowLimits(
                title = "حد پایین دبی لحظه ای",
                flowValue = minFlow,
                onIncrease = {
                    if (minFlow < 100) minFlow++
                },
                onDecrease = {
                    if (minFlow > 1) minFlow--
                }
            )

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,

                ) {

                ButtonItems(
                    textButton1 = "تنظیم دبی",
                    textButton2 = "دریافت دبی",
                    textToastSetting = "حد بالا تنظیم شد : $maxFlow\nحد پایین تنظیم شد : $minFlow",
                    textToastReceive = "حد بالا دریافت شد :$maxFlow\n حد پایین دریافت شد : $minFlow ",
                    onSettingClick = {

                    },
                    onReceiveClick = {

                    }
                )

            }
        }
    }
}

@Composable
fun ItemsSettingInstantaneousFlowLimits(
    title: String,
    flowValue: Int,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium
        )

        Box(
            modifier = Modifier
                .border(
                    width = 3.dp,
                    color = MaterialTheme.colorScheme.outline,
                    shape = MaterialTheme.shapes.large
                )
                .padding(
                    horizontal = 10.dp,
                    vertical = 6.dp
                )
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = onIncrease
                ) {
                    Text("▲")
                }

                Text(
                    text = "$flowValue لیتر بر ثانیه",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                IconButton(
                    onClick = onDecrease
                ) {
                    Text("▼")
                }

            }

        }

    }

}

@Composable
fun ButtonItems(
    textButton1: String,
    textButton2: String,
    textToastSetting: String,
    textToastReceive: String,
    onSettingClick: () -> Unit = {},
    onReceiveClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val interactionSource1 = remember { MutableInteractionSource() }
    val interactionSource2 = remember { MutableInteractionSource() }
    val isPressed1 by interactionSource1.collectIsPressedAsState()
    val isPressed2 by interactionSource2.collectIsPressedAsState()

    val containerColorSetting by animateColorAsState(
        targetValue = if (isPressed1)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.secondaryContainer,
        label = ""
    )

    val containerColorReceive by animateColorAsState(
        targetValue = if (isPressed2)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.secondaryContainer,
        label = ""
    )

    Row(
        verticalAlignment = Alignment.CenterVertically,


        ) {
        Button(
            onClick = {
                onSettingClick()
                Toast.makeText(
                    context,
                    textToastSetting,
                    Toast.LENGTH_SHORT
                ).show()
            },
            interactionSource = interactionSource1,
            colors = ButtonDefaults.buttonColors(
                containerColor = containerColorSetting,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            shape = MaterialTheme.shapes.small
        ) {
            Text(textButton1)
        }

    }
    Spacer(Modifier.width(20.dp))


    Button(
        onClick = {
            onReceiveClick()
            Toast.makeText(
                context,
                textToastReceive,
                Toast.LENGTH_SHORT
            ).show()
        },
        interactionSource = interactionSource2,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColorReceive,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        ),
        shape = MaterialTheme.shapes.small
    ) {
        Text(textButton2)
    }

}