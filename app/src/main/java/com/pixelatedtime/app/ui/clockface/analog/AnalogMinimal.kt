package com.pixelatedtime.app.ui.clockface.analog

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import com.pixelatedtime.app.ui.clockface.TimeState
import com.pixelatedtime.app.ui.theme.AccentCyan
import com.pixelatedtime.app.ui.theme.Black
import com.pixelatedtime.app.ui.theme.White
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@Composable
fun AnalogMinimal(time: TimeState) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val radius = min(cx, cy) * 0.88f

            // Only 12 and 6 markers
            for (i in listOf(0, 6)) {
                val angle = Math.toRadians((i * 30 - 90).toDouble())
                val outerR = radius
                val innerR = radius * 0.88f
                drawLine(
                    color = White,
                    start = Offset(cx + cos(angle).toFloat() * innerR, cy + sin(angle).toFloat() * innerR),
                    end = Offset(cx + cos(angle).toFloat() * outerR, cy + sin(angle).toFloat() * outerR),
                    strokeWidth = 2f,
                    cap = StrokeCap.Round
                )
            }

            // Hour hand
            drawMinimalHand(cx, cy, radius * 0.45f, (time.hour % 12) * 30f + time.minute * 0.5f, White, 3.5f)
            // Minute hand
            drawMinimalHand(cx, cy, radius * 0.70f, time.minute * 6f + time.second * 0.1f, White, 2f)

            // Center dot
            drawCircle(AccentCyan, 3f, Offset(cx, cy))
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawMinimalHand(
    cx: Float, cy: Float, length: Float, degrees: Float, color: Color, width: Float
) {
    val angle = Math.toRadians((degrees - 90).toDouble())
    drawLine(
        color = color,
        start = Offset(cx, cy),
        end = Offset(cx + cos(angle).toFloat() * length, cy + sin(angle).toFloat() * length),
        strokeWidth = width,
        cap = StrokeCap.Round
    )
}
