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
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.pixelatedtime.app.ui.clockface.TimeState
import com.pixelatedtime.app.ui.theme.AccentGreen
import com.pixelatedtime.app.ui.theme.Black
import com.pixelatedtime.app.ui.theme.DimWhite
import com.pixelatedtime.app.ui.theme.SubtleGray
import com.pixelatedtime.app.ui.theme.White
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@Composable
fun AnalogDots(time: TimeState) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val radius = min(cx, cy) * 0.88f

            // Hour dots
            for (i in 0 until 12) {
                val angle = Math.toRadians((i * 30 - 90).toDouble())
                val dotR = radius * 0.90f
                val x = cx + cos(angle).toFloat() * dotR
                val y = cy + sin(angle).toFloat() * dotR
                val dotSize = if (i % 3 == 0) 4.5f else 2.5f
                val dotColor = if (i % 3 == 0) White else SubtleGray
                drawCircle(dotColor, dotSize, Offset(x, y))
            }

            // Hands
            drawDotsHand(cx, cy, radius * 0.48f, (time.hour % 12) * 30f + time.minute * 0.5f, White, 3.5f)
            drawDotsHand(cx, cy, radius * 0.70f, time.minute * 6f + time.second * 0.1f, DimWhite, 2f)
            drawDotsHand(cx, cy, radius * 0.75f, time.second * 6f, AccentGreen, 1f)

            drawCircle(AccentGreen, 3f, Offset(cx, cy))
        }
    }
}

private fun DrawScope.drawDotsHand(cx: Float, cy: Float, length: Float, degrees: Float, color: Color, width: Float) {
    val angle = Math.toRadians((degrees - 90).toDouble())
    drawLine(
        color = color,
        start = Offset(cx, cy),
        end = Offset(cx + cos(angle).toFloat() * length, cy + sin(angle).toFloat() * length),
        strokeWidth = width,
        cap = StrokeCap.Round
    )
}
