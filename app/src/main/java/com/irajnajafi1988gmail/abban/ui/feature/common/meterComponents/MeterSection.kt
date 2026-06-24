package com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.irajnajafi1988gmail.abban.ui.theme.PaleBlue


@Composable
fun MeterSection(
    content: @Composable () -> Unit
) {
    Column {

        content()

        Spacer(modifier = Modifier.height(8.dp))

        HorizontalDivider(
            thickness = 3.dp,
            color = PaleBlue.copy(alpha = 0.5f)
        )

        Spacer(modifier = Modifier.height(10.dp))
    }
}