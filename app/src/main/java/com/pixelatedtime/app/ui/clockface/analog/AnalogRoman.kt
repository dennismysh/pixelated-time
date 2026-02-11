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
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import com.pixelatedtime.app.ui.clockface.TimeState
import com.pixelatedtime.app.ui.theme.AccentAmber
import com.pixelatedtime.app.ui.theme.Black
import com.pixelatedtime.app.ui.theme.DimWhite
import com.pixelatedtime.app.ui.theme.LocalClockFontFamily
import com.pixelatedtime.app.ui.theme.White
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

private val romanNumerals = listOf("XII", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI")

@Composable
fun AnalogRoman(time: TimeState) {
    val density = LocalDensity.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val radius = min(cx, cy) * 0.88f

            // Roman numeral labels
            val textPaint = android.graphics.Paint().apply {
                color = android.graphics.Color.WHITE
                textAlign = android.graphics.Paint.Align.CENTER
                isAntiAlias = true
                textSize = with(density) { 11.sp.toPx() }
                typeface = android.graphics.Typeface.MONOSPACE
            }

            for (i in 0 until 12) {
                val angle = Math.toRadians((i * 30 - 90).toDouble())
                val textR = radius * 0.78f
                val x = cx + cos(angle).toFloat() * textR
                val y = cy + sin(angle).toFloat() * textR - (textPaint.ascent() + textPaint.descent()) / 2f
                drawContext.canvas.nativeCanvas.drawText(romanNumerals[i], x, y, textPaint)
            }

            // Hands
            drawRomanHand(cx, cy, radius * 0.42f, (time.hour % 12) * 30f + time.minute * 0.5f, White, 4f)
            drawRomanHand(cx, cy, radius * 0.60f, time.minute * 6f + time.second * 0.1f, DimWhite, 2.5f)
            drawRomanHand(cx, cy, radius * 0.65f, time.second * 6f, AccentAmber, 1f)

            drawCircle(AccentAmber, 3.5f, Offset(cx, cy))
        }
    }
}

private fun DrawScope.drawRomanHand(cx: Float, cy: Float, length: Float, degrees: Float, color: Color, width: Float) {
    val angle = Math.toRadians((degrees - 90).toDouble())
    drawLine(
        color = color,
        start = Offset(cx, cy),
        end = Offset(cx + cos(angle).toFloat() * length, cy + sin(angle).toFloat() * length),
        strokeWidth = width,
        cap = StrokeCap.Round
    )
}
