package com.irajnajafi1988gmail.abban.ui.feature.common.moduleComponents

import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.irajnajafi1988gmail.abban.ui.theme.PaleBlue

@Composable
fun ModuleSection(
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