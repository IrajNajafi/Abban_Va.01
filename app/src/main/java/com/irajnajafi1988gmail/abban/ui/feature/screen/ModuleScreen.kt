package com.irajnajafi1988gmail.abban.ui.feature.screen

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.irajnajafi1988gmail.abban.ui.feature.common.moduleComponents.*
import androidx.compose.material3.HorizontalDivider
import com.irajnajafi1988gmail.abban.ui.theme.PaleBlue

@Composable
fun ModuleScreen() {

    var selectedType1 by remember { mutableStateOf("") }
    var selectedType2 by remember { mutableStateOf("") }
    var selectedType3 by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            SettingsCard(
                title = "تنظیم نوع ارسال",
                selectedType = selectedType1,
                text1 = "Gsm",
                text2 = "Gps",
                onTypeSelected = { selectedType1 = it }
            )

            SettingsCard(
                title = "تنظیمات صرفه جویی در روز",
                selectedType = selectedType2,
                text1 = "فعال",
                text2 = "Reset",
                onTypeSelected = { selectedType2 = it }
            )

            SettingsCard(
                title = "تنظیمات تاریخ و زمان",
                selectedType = selectedType3,
                text1 = "دریافت",
                text2 = "تنظیم",
                onTypeSelected = { selectedType3 = it }
            )
        }

        Spacer(Modifier.height(8.dp))

        HorizontalDivider(thickness = 3.dp, color = PaleBlue.copy(alpha = 0.5f))

        Spacer(Modifier.height(10.dp))

        ModuleSection {
            ModemTimeCard(
                title = "تنظیم زمان روشن ماندن مودم",
                textButton1 = "تنظیم",
                textButton2 = "دریافت"
            )
        }

        ModuleSection {
            ModemTimeCard(
                title = "تنظیم زمان نمونه برداری",
                textButton1 = "تنظیم",
                textButton2 = "دریافت"
            )
        }

        ModuleSection {
            SettingTheSerialNumber(
                title = "تنظیم شماره سریال ماژول",
                textButton1 = "تنظیم",
                textButton2 = "دریافت"
            )
        }

        ModuleSection {
            TCP_IP_CenterSetup(
                title = "تنظیم TCP/IP مرکز",
                port = "پورت",
                ip = "Ip",
                textButton = "تنظیم TCP / IP"
            )
        }

        ModuleSection {
            SetThePacket(
                title = "تنظیم پکت",
                text1 = "دوره زمانی انتقال",
                text2 = "حداقل اعتبار سیم کارت",
                textButton = "تنظیم مقادیر"
            )
        }

        ModuleSection {
            SettingTheCenterNumber(
                title = "تنظیم شماره مرکز",
                text = "شماره مرکز",
                textButton = "تنظیم شماره مرکز"
            )
        }
    }
}