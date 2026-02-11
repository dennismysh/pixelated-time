package com.pixelatedtime.app.ui.clockface.analog

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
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
fun AnalogClassic(time: TimeState) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val radius = min(cx, cy) * 0.88f

            // Hour markers
            for (i in 0 until 12) {
                val angle = Math.toRadians((i * 30 - 90).toDouble())
                val outerR = radius
                val innerR = radius * 0.85f
                val cos = cos(angle).toFloat()
                val sin = sin(angle).toFloat()
                drawLine(
                    color = White,
                    start = Offset(cx + cos * innerR, cy + sin * innerR),
                    end = Offset(cx + cos * outerR, cy + sin * outerR),
                    strokeWidth = 3f,
                    cap = StrokeCap.Round
                )
            }

            // Minute markers
            for (i in 0 until 60) {
                if (i % 5 != 0) {
                    val angle = Math.toRadians((i * 6 - 90).toDouble())
                    val outerR = radius
                    val innerR = radius * 0.92f
                    val cos = cos(angle).toFloat()
                    val sin = sin(angle).toFloat()
                    drawLine(
                        color = SubtleGray,
                        start = Offset(cx + cos * innerR, cy + sin * innerR),
                        end = Offset(cx + cos * outerR, cy + sin * outerR),
                        strokeWidth = 1f,
                        cap = StrokeCap.Round
                    )
                }
            }

            drawHand(cx, cy, radius * 0.50f, (time.hour % 12) * 30f + time.minute * 0.5f, White, 4f)
            drawHand(cx, cy, radius * 0.72f, time.minute * 6f + time.second * 0.1f, DimWhite, 2.5f)
            drawHand(cx, cy, radius * 0.78f, time.second * 6f, AccentGreen, 1.2f)

            // Center dot
            drawCircle(AccentGreen, 4f, Offset(cx, cy))
        }
    }
}

private fun DrawScope.drawHand(cx: Float, cy: Float, length: Float, degrees: Float, color: androidx.compose.ui.graphics.Color, width: Float) {
    val angle = Math.toRadians((degrees - 90).toDouble())
    drawLine(
        color = color,
        start = Offset(cx, cy),
        end = Offset(cx + cos(angle).toFloat() * length, cy + sin(angle).toFloat() * length),
        strokeWidth = width,
        cap = StrokeCap.Round
    )
}
