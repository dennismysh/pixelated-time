package com.pixelatedtime.app.ui.clockface.digital

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pixelatedtime.app.ui.clockface.TimeState
import com.pixelatedtime.app.ui.theme.AccentCyan
import com.pixelatedtime.app.ui.theme.AccentGreen
import com.pixelatedtime.app.ui.theme.Black
import com.pixelatedtime.app.ui.theme.DimWhite
import com.pixelatedtime.app.ui.theme.LocalClockFontFamily
import com.pixelatedtime.app.ui.theme.MediumGray
import com.pixelatedtime.app.ui.theme.White

@Composable
fun DigitalBinary(time: TimeState) {
    val fontFamily = LocalClockFontFamily.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            // Header labels
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("H", fontFamily = fontFamily, fontSize = 10.sp, color = DimWhite)
                Text("M", fontFamily = fontFamily, fontSize = 10.sp, color = DimWhite)
                Text("S", fontFamily = fontFamily, fontSize = 10.sp, color = DimWhite)
            }

            // Binary rows (6 bits each, top = MSB)
            for (bit in 5 downTo 0) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BinaryDot(value = time.hour, bit = bit, activeColor = AccentCyan)
                    BinaryDot(value = time.minute, bit = bit, activeColor = AccentGreen)
                    BinaryDot(value = time.second, bit = bit, activeColor = White)
                }
            }

            // Decimal readout
            Text(
                text = "%02d:%02d:%02d".format(time.hour, time.minute, time.second),
                fontFamily = fontFamily,
                fontSize = 11.sp,
                color = DimWhite,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
private fun BinaryDot(value: Int, bit: Int, activeColor: androidx.compose.ui.graphics.Color) {
    val isOn = (value shr bit) and 1 == 1
    Box(
        modifier = Modifier
            .size(14.dp)
            .clip(RoundedCornerShape(3.dp))
            .background(if (isOn) activeColor else MediumGray)
    )
}
