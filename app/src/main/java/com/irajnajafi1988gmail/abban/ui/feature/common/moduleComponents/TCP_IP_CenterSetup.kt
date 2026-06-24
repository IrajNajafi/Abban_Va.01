package com.irajnajafi1988gmail.abban.ui.feature.common.moduleComponents

import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.material3.OutlinedTextField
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
fun TCP_IP_CenterSetup (
    modifier: Modifier = Modifier,
    title: String,
    port: String,
    ip: String,
    textButton: String
){
    var serialPort by remember {
        mutableStateOf("")
    }
    var serialIp by remember {
        mutableStateOf("")
    }

    val context = LocalContext.current

    val interactionSource1 = remember { MutableInteractionSource() }

    val isPressed by interactionSource1.collectIsPressedAsState()
    val containerColor by animateColorAsState(
        targetValue =
            if (isPressed)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.secondaryContainer,
        label = ""
    )

    OutlinedCard(
        modifier = modifier.fillMaxWidth()
            .padding(10.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(6.dp)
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

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {

                Text(
                    text = port,
                    modifier = Modifier.width(50.dp)
                )

                OutlinedTextField(
                    value = serialPort,
                    onValueChange = {
                        serialPort = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = {
                        Text(port)
                    }
                )
            }


            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,

            ) {

                Text(
                    text = ip,
                    modifier = Modifier.width(50.dp)
                )

                OutlinedTextField(
                    value = serialIp,
                    onValueChange = {
                        serialIp = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = {
                        Text(ip)
                    }
                )
            }
            Spacer(modifier = Modifier.height(12.dp))


            Button(
                onClick = {
                    if (serialPort.isEmpty() || serialIp.isEmpty()) {

                        Toast.makeText(
                            context,
                            "لطفاً همه فیلدها را پر کنید",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else {

                        Toast.makeText(
                            context,
                            "پورت: $serialPort  |  IP: $serialIp تنظیم شد",
                            Toast.LENGTH_SHORT
                        ).show()

                    }
                },
                interactionSource = interactionSource1,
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