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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp


@Composable
fun ValuesOfSensors(
    title: String,
    textButton1: String,
    textButton2: String,
) {
    val context = LocalContext.current

    val button1 = remember { MutableInteractionSource() }
    val button2 = remember { MutableInteractionSource() }

    val isPressed1 by button1.collectIsPressedAsState()
    val isPressed2 by button2.collectIsPressedAsState()

    var s1 by remember { mutableStateOf("100") }
    var s2 by remember { mutableStateOf("200") }
    var s3 by remember { mutableStateOf("300") }

    val button1Color by animateColorAsState(
        targetValue = if (isPressed1)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.secondaryContainer,
        label = ""
    )

    val button2Color by animateColorAsState(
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
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {

        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ================= Sensors =================
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("سنسور 1: $s1")
                Text("سنسور 2: $s2")
                Text("سنسور 3: $s3")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ================= Buttons =================
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.Center
            ) {

                Button(
                    onClick = {
                        // آپدیت سنسورها
                        s1 = (100..999).random().toString()
                        s2 = (100..999).random().toString()
                        s3 = (100..999).random().toString()

                        Toast.makeText(
                            context,
                            "سنسورها خوانده شد: $s1 , $s2 , $s3",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    interactionSource = button1,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = button1Color,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    ),
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(textButton1)
                }
                Spacer(Modifier.width(20.dp))

                Button(
                    onClick = {
                        Toast.makeText(
                            context,
                            "توقف سنسورها",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    interactionSource = button2,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = button2Color,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    ),
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(textButton2)
                }
            }
        }
    }
}