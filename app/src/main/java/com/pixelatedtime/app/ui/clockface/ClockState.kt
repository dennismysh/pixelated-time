package com.pixelatedtime.app.ui.clockface

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import java.util.Calendar

data class TimeState(
    val hour: Int,
    val minute: Int,
    val second: Int,
    val hour12: Int,
    val isPm: Boolean,
    val millis: Long
) {
    companion object {
        fun now(): TimeState {
            val cal = Calendar.getInstance()
            val h = cal.get(Calendar.HOUR_OF_DAY)
            return TimeState(
                hour = h,
                minute = cal.get(Calendar.MINUTE),
                second = cal.get(Calendar.SECOND),
                hour12 = if (h % 12 == 0) 12 else h % 12,
                isPm = h >= 12,
                millis = cal.get(Calendar.MILLISECOND).toLong()
            )
        }
    }
}

@Composable
fun rememberTimeState(): TimeState {
    var tick by remember { mutableLongStateOf(System.currentTimeMillis()) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(100)
            tick = System.currentTimeMillis()
        }
    }

    return remember(tick) { TimeState.now() }
}
