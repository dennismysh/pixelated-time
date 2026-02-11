package com.pixelatedtime.app.ui.clockface.digital

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.pixelatedtime.app.ui.clockface.TimeState
import com.pixelatedtime.app.ui.theme.AccentGreen
import com.pixelatedtime.app.ui.theme.Black
import com.pixelatedtime.app.ui.theme.DimWhite
import com.pixelatedtime.app.ui.theme.LocalClockFontFamily
import com.pixelatedtime.app.ui.theme.White

@Composable
fun DigitalStandard(time: TimeState) {
    val fontFamily = LocalClockFontFamily.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "%02d:%02d".format(time.hour, time.minute),
                fontFamily = fontFamily,
                fontSize = 48.sp,
                color = White,
                textAlign = TextAlign.Center
            )
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "%02d".format(time.second),
                    fontFamily = fontFamily,
                    fontSize = 20.sp,
                    color = AccentGreen,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = " " + if (time.isPm) "PM" else "AM",
                    fontFamily = fontFamily,
                    fontSize = 12.sp,
                    color = DimWhite,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
