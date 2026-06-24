package com.irajnajafi1988gmail.abban.ui.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.irajnajafi1988gmail.abban.ui.feature.common.tabs.AbbanTabs
import com.irajnajafi1988gmail.abban.ui.feature.common.tabs.AbbanTopBar

@Composable
fun MAinScreen() {
    Scaffold(
        topBar = {
            AbbanTopBar()
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            AbbanTabs()

        }
    }
}