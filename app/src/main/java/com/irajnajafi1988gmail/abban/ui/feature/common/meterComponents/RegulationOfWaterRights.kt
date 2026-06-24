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
fun RegulationOfWaterRights(
    title: String,
    text: String,
    textButton: String,
    textToastIcon: String,
    textToastButton: String

) {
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


            ItemsRegulationOfWaterRights(
                text = text,
                textButton = textButton,
                textToastIcon = textToastIcon,
                textToastButton = textToastButton

            )

        }
    }
}

@Composable
fun ItemsRegulationOfWaterRights(
    text: String,
    textButton: String,
    textToastIcon: String,
    textToastButton: String,


    ) {
    val context = LocalContext.current
    var up by remember { mutableStateOf(1) }
    val interaction = remember { MutableInteractionSource() }
    val isPressed by interaction.collectIsPressedAsState()


    val containerColorSetting by animateColorAsState(
        targetValue = if (isPressed)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.secondaryContainer,
        label = ""
    )
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(text)
        Box(
            modifier = Modifier
                .border(
                    width = 3.dp,
                    color = MaterialTheme.colorScheme.outline,
                    shape = MaterialTheme.shapes.large
                )
                .padding(horizontal = 3.dp, vertical = 3.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = {
                        if (up < 100) up++
                    }
                ) {
                    Text(
                        "▲",


                        )
                }


                Text(
                    text = "$up $textToastIcon ",
                    style = MaterialTheme.typography.titleMedium
                )


                IconButton(
                    onClick = {
                        if (up > 1) up--
                    }
                ) {
                    Text(
                        "▼",
                    )
                }


            }
        }
        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                Toast.makeText(
                    context,
                    textToastButton,
                    Toast.LENGTH_SHORT
                ).show()
            },
            interactionSource = interaction,
            colors = ButtonDefaults.buttonColors(
                containerColor = containerColorSetting,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            shape = MaterialTheme.shapes.small
        ) {
            Text(textButton)
        }

    }
}

