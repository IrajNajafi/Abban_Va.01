package com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents

import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun ControlValve(
    title: String
){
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
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )


            Spacer(modifier = Modifier.height(16.dp))

                ItemsControlValve(
                    label = "باز کردن شیر کنترل",
                    textButton = "Valve On ",
                    textToast = "شیر کنترل باز شد"

                )
                Spacer(Modifier.height(10.dp))

                ItemsControlValve(
                    label = "بستن شیر کنترل   ",
                    textButton = "Valve OFF",
                    textToast = "شیر کنترل بسته شد"

                )
            }


        }
    }



@Composable
fun ItemsControlValve(
    label: String,
    textButton: String,
    textToast: String
){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center

    ) {
        val context = LocalContext.current

        val interactionSource = remember { MutableInteractionSource() }
        val isPressed1 by interactionSource.collectIsPressedAsState()

        val containerColor1 by animateColorAsState(
            targetValue = if (isPressed1)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.secondaryContainer,
            label = ""
        )


        val interactionSource2 = remember { MutableInteractionSource() }
        val isPressed2 by interactionSource.collectIsPressedAsState()

        val containerColor2 by animateColorAsState(
            targetValue = if (isPressed1)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.secondaryContainer,
            label = ""
        )
        Text(label)
        Spacer(Modifier.width(10.dp))
        Button(
            onClick = {

                Toast.makeText(
                    context,
                    textToast,
                    Toast.LENGTH_SHORT
                ).show()
            },
            interactionSource = interactionSource,
            colors = ButtonDefaults.buttonColors(
                containerColor = containerColor1,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            shape = MaterialTheme.shapes.small
        ) {
            Text(textButton)
        }

    }
}