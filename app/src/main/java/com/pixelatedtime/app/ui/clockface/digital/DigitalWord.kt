package com.pixelatedtime.app.ui.clockface.digital

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pixelatedtime.app.ui.clockface.TimeState
import com.pixelatedtime.app.ui.theme.AccentAmber
import com.pixelatedtime.app.ui.theme.Black
import com.pixelatedtime.app.ui.theme.DimWhite
import com.pixelatedtime.app.ui.theme.LocalClockFontFamily

private val onesWords = arrayOf(
    "", "one", "two", "three", "four", "five",
    "six", "seven", "eight", "nine", "ten",
    "eleven", "twelve", "thirteen", "fourteen", "fifteen",
    "sixteen", "seventeen", "eighteen", "nineteen"
)

private val tensWords = arrayOf(
    "", "", "twenty", "thirty", "forty", "fifty"
)

private fun minuteToWords(m: Int): String = when {
    m == 0 -> "o'clock"
    m < 20 -> onesWords[m]
    m % 10 == 0 -> tensWords[m / 10]
    else -> "${tensWords[m / 10]}-${onesWords[m % 10]}"
}

private fun hourToWords(h: Int): String {
    val h12 = if (h % 12 == 0) 12 else h % 12
    return onesWords[h12]
}

@Composable
fun DigitalWord(time: TimeState) {
    val fontFamily = LocalClockFontFamily.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = hourToWords(time.hour),
                fontFamily = fontFamily,
                fontSize = 26.sp,
                color = AccentAmber,
                textAlign = TextAlign.Center
            )
            Text(
                text = minuteToWords(time.minute),
                fontFamily = fontFamily,
                fontSize = 20.sp,
                color = DimWhite,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 2.dp)
            )
            Text(
                text = if (time.isPm) "pm" else "am",
                fontFamily = fontFamily,
                fontSize = 12.sp,
                color = DimWhite,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
