package com.irajnajafi1988gmail.abban.ui.feature.common.moduleComponents

import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.border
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

@Composable
fun SetThePacket(
    title: String,
    text1: String,
    text2: String,
    textButton: String
) {

    var time1 by remember { mutableStateOf(1) }
    var time2 by remember { mutableStateOf("1") }

    val context = LocalContext.current
    val interactionSource = remember { MutableInteractionSource() }
    val interactionSource2 = remember { MutableInteractionSource() }

    val isPressed by interactionSource.collectIsPressedAsState()

    val containerColor by animateColorAsState(
        targetValue =
            if (isPressed)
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
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ===== TITLE =====
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                // ===== ITEM 1 =====
                Text(text1)

                Box(
                    modifier = Modifier
                        .border(
                            width = 3.dp,
                            color = MaterialTheme.colorScheme.outline,
                            shape = MaterialTheme.shapes.small
                        )
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {

                    Row(verticalAlignment = Alignment.CenterVertically) {

                        IconButton(onClick = { if (time1 < 100) time1++ }) {
                            Text("▲")
                        }

                        Text("$time1 دقیقه")

                        IconButton(onClick = { if (time1 > 1) time1-- }) {
                            Text("▼")
                        }
                    }
                }

                Spacer(Modifier.width(8.dp))

                // ===== ITEM 2 (REAL FIXED PART) =====
                Text(text2)

                Box(
                    modifier = Modifier
                        .border(
                            width = 3.dp,
                            color = MaterialTheme.colorScheme.outline,
                            shape = MaterialTheme.shapes.large
                        )
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {

                    Row(verticalAlignment = Alignment.CenterVertically) {

                        IconButton(
                            onClick = {
                                val current = time2.toIntOrNull() ?: 1
                                if (current < 100) {
                                    time2 = (current + 1).toString()
                                }
                            }
                        ) {
                            Text("▲")
                        }

                        BasicTextField(
                            value = time2,
                            onValueChange = {
                                if (it.isEmpty() || (it.all { ch -> ch.isDigit() } && it.length <= 6)) {
                                    time2 = it
                                }
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            textStyle = MaterialTheme.typography.titleMedium.copy(
                                color = MaterialTheme.colorScheme.onSurface
                            ),
                            modifier = Modifier.width(80.dp)
                        )

                        Text(" ریال")

                        IconButton(
                            onClick = {
                                val current = time2.toIntOrNull() ?: 1
                                if (current > 1) {
                                    time2 = (current - 1).toString()
                                }
                            }
                        ) {
                            Text("▼")
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // ===== BUTTON (FIXED ONLY) =====
            Button(
                onClick = {
                    Toast.makeText(
                        context,
                        " تنظیمات انجام شد | $time1 دقیقه | $time2 ریال",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                interactionSource = interactionSource2,
                colors = ButtonDefaults.buttonColors(
                    containerColor = containerColor,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                ),
                shape = MaterialTheme.shapes.small
            ) {
                Text(textButton)
            }
        }
    }
}