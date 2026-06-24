package com.irajnajafi1988gmail.abban.ui.feature.common.tabs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.irajnajafi1988gmail.abban.ui.feature.screen.MeterScreen
import com.irajnajafi1988gmail.abban.ui.feature.screen.MeterSettingsScreen
import com.irajnajafi1988gmail.abban.ui.feature.screen.ModuleScreen
import com.irajnajafi1988gmail.abban.ui.feature.screen.ReadingMeterDataScreen
import com.irajnajafi1988gmail.abban.ui.feature.screen.SimCardScreen
import com.irajnajafi1988gmail.abban.ui.theme.SkyBlue

@Composable
fun AbbanTabs(
    modifier: Modifier = Modifier
) {
    val tabs = listOf(
        "ماژول",
        "کنتور",
        "سیم کارت",
        "خواندن داده های کنتور",
        "تنظیمات کنتور"
    )
    var selectedTab by remember { mutableIntStateOf(0) }

    Column(modifier = modifier.fillMaxSize()) {
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            edgePadding = 8.dp,
            //Animated line color under tab
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = SkyBlue,
                    height = 3.dp
                )
            },
            containerColor = MaterialTheme.colorScheme.surface

        ) {
            tabs.forEachIndexed { index, title ->

                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },

                    text = {
                        Text(
                            title,
                            color = if (selectedTab == index)
                                SkyBlue
                            else
                                MaterialTheme.colorScheme.onSurface,
                            fontSize = 15.sp
                        )
                    }


                )

            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        when (selectedTab) {
            0-> ModuleScreen()
            1 -> MeterScreen()
            2 -> SimCardScreen()
            3 -> ReadingMeterDataScreen()
            4 -> MeterSettingsScreen()
        }
    }

    }

