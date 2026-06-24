package com.irajnajafi1988gmail.abban.ui.feature.common.moduleComponents

import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun SettingsCard(
    title: String,
    text1: String,
    text2: String,
    selectedType: String,
    onTypeSelected: (String) -> Unit


) {
    val context = LocalContext.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val containerColor by animateColorAsState(
        targetValue = if (isPressed)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.secondaryContainer,
        label = ""
    )
    OutlinedCard(
        modifier = Modifier
            .width(300.dp),
        border = CardDefaults.outlinedCardBorder(),
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        shape = MaterialTheme.shapes.medium

    ) {
        Column(
            modifier = Modifier
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text1,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,

                    )

                RadioButton(
                    selected = selectedType == text1,
                    onClick = { onTypeSelected(text1) },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = MaterialTheme.colorScheme.primary,
                        unselectedColor = MaterialTheme.colorScheme.outline
                    )

                )
                Spacer(modifier = Modifier.width(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(text2)


                    RadioButton(
                        selected = selectedType == text2,
                        onClick = { onTypeSelected(text2) },
                        colors = RadioButtonDefaults.colors(
                            selectedColor = MaterialTheme.colorScheme.primary,
                            unselectedColor = MaterialTheme.colorScheme.outline
                        )

                    )
                }
                Button(
                    onClick = {

                        if (selectedType.isNotEmpty()) {

                            Toast.makeText(
                                context,
                                "$selectedType انتخاب و ذخیره شد",
                                Toast.LENGTH_SHORT
                            ).show()

                        } else {

                            Toast.makeText(
                                context,
                                "لطفا یک گزینه انتخاب کنید",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    },

                    interactionSource = interactionSource,

                    colors = ButtonDefaults.buttonColors(
                        containerColor = containerColor,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    ),

                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = "ارسال",
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

        }

    }
}
