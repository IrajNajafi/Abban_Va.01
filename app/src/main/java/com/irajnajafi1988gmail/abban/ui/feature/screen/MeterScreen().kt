package com.irajnajafi1988gmail.abban.ui.feature.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents.AdjustingTheFlowCoefficient
import com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents.ControlValve
import com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents.MeterSection
import com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents.RegulationOfWaterRights
import com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents.SettingInstantaneousFlowLimits
import com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents.SettingTheCourseConsumptionTime
import com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents.SettingTheInitialMeterValue
import com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents.SettingTheMeterCorrectionFactor
import com.irajnajafi1988gmail.abban.ui.feature.common.meterComponents.ValuesOfSensors

@Composable
fun MeterScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(Modifier.height(10.dp))

        MeterSection {
            SettingTheInitialMeterValue(
                title = "تنظیم مقدار اولیه کنتور",
                textButton1 = "تنظیم مقدار اولیه",
                textButton2 = "تنظیم مقدار کنتور",

                )
        }
        MeterSection {
            ValuesOfSensors(
                title = "مغادیر سنسورها",
                textButton1 = "خواندن",
                textButton2 = "توقف"
            )
        }
        MeterSection {
            SettingTheMeterCorrectionFactor(
                title = "تنظیم ضریب تصیح کنتور",
                text = "ضریب تصیح : ",
                textButton1 = "تنظیم ضریب",
                textButton2 = "دریافت ضریب"
            )
        }
        MeterSection {
            AdjustingTheFlowCoefficient(
                title = "تنظیم ضریب دبی"
            )
        }
        MeterSection {
            SettingInstantaneousFlowLimits(
                title = "تنظیم حد های دبی لحظه ای"

            )
        }
        MeterSection {
            SettingTheCourseConsumptionTime(
                title = "تنظیم زمان مصرف دوره"
            )
        }
        MeterSection {
            ControlValve(
                title = "  تنظیمات شیر کنترل"
            )
        }
        MeterSection {
            RegulationOfWaterRights(
                title = "تنظیم حق آبه",
                text = "حق آبه",
                textButton = "تنظیم حق آبه",
                textToastIcon = "متر مکعب",
                textToastButton = "حق آبه تنظیم شد"
            )
        }
        MeterSection {
            RegulationOfWaterRights(
                title = "مانده سهمیه",
                text = "سهمیه",
                textButton ="دریافت  سهمیه",
                textToastIcon = "متر مکعب",
                textToastButton = "دریافت مانده سهمیه"
            )
        }


    }
}