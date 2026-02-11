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
import com.pixelatedtime.app.ui.theme.AccentCyan
import com.pixelatedtime.app.ui.theme.Black
import com.pixelatedtime.app.ui.theme.DimWhite
import com.pixelatedtime.app.ui.theme.SubtleGray
import com.pixelatedtime.app.ui.theme.White
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@Composable
fun AnalogIndices(time: TimeState) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val radius = min(cx, cy) * 0.88f

            // All 60 tick marks
            for (i in 0 until 60) {
                val angle = Math.toRadians((i * 6 - 90).toDouble())
                val isHour = i % 5 == 0
                val outerR = radius
                val innerR = if (isHour) radius * 0.82f else radius * 0.90f
                val cos = cos(angle).toFloat()
                val sin = sin(angle).toFloat()
                drawLine(
                    color = if (isHour) White else SubtleGray,
                    start = Offset(cx + cos * innerR, cy + sin * innerR),
                    end = Offset(cx + cos * outerR, cy + sin * outerR),
                    strokeWidth = if (isHour) 2.5f else 1f,
                    cap = StrokeCap.Butt
                )
            }

            // Hands
            drawIndicesHand(cx, cy, radius * 0.45f, (time.hour % 12) * 30f + time.minute * 0.5f, White, 4f)
            drawIndicesHand(cx, cy, radius * 0.68f, time.minute * 6f + time.second * 0.1f, DimWhite, 2f)
            drawIndicesHand(cx, cy, radius * 0.74f, time.second * 6f, AccentCyan, 1f)

            drawCircle(AccentCyan, 3f, Offset(cx, cy))
        }
    }
}

private fun DrawScope.drawIndicesHand(cx: Float, cy: Float, length: Float, degrees: Float, color: Color, width: Float) {
    val angle = Math.toRadians((degrees - 90).toDouble())
    drawLine(
        color = color,
        start = Offset(cx, cy),
        end = Offset(cx + cos(angle).toFloat() * length, cy + sin(angle).toFloat() * length),
        strokeWidth = width,
        cap = StrokeCap.Round
    )
}
