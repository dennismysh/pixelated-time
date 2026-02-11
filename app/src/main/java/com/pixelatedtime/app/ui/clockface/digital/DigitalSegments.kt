package com.pixelatedtime.app.ui.clockface.digital

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.pixelatedtime.app.ui.clockface.TimeState
import com.pixelatedtime.app.ui.theme.AccentCyan
import com.pixelatedtime.app.ui.theme.Black
import com.pixelatedtime.app.ui.theme.DarkGray
import kotlin.math.min

//  _
// |_|  segments: top, topRight, bottomRight, bottom, bottomLeft, topLeft, middle
// |_|
//
// Segment map per digit
private val segmentMap = arrayOf(
    booleanArrayOf(true, true, true, true, true, true, false),      // 0
    booleanArrayOf(false, true, true, false, false, false, false),   // 1
    booleanArrayOf(true, true, false, true, true, false, true),      // 2
    booleanArrayOf(true, true, true, true, false, false, true),      // 3
    booleanArrayOf(false, true, true, false, false, true, true),     // 4
    booleanArrayOf(true, false, true, true, false, true, true),      // 5
    booleanArrayOf(true, false, true, true, true, true, true),       // 6
    booleanArrayOf(true, true, true, false, false, false, false),    // 7
    booleanArrayOf(true, true, true, true, true, true, true),        // 8
    booleanArrayOf(true, true, true, true, false, true, true),       // 9
)

@Composable
fun DigitalSegments(time: TimeState) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            val digitH = h * 0.40f
            val digitW = digitH * 0.50f
            val segThick = digitW * 0.14f
            val colonW = segThick * 2.5f
            val spacing = digitW * 0.15f

            val totalW = digitW * 4 + colonW + spacing * 4
            val startX = (w - totalW) / 2f
            val startY = (h - digitH) / 2f

            val h1 = time.hour / 10
            val h2 = time.hour % 10
            val m1 = time.minute / 10
            val m2 = time.minute % 10

            var x = startX
            drawSevenSegDigit(h1, x, startY, digitW, digitH, segThick, AccentCyan)
            x += digitW + spacing
            drawSevenSegDigit(h2, x, startY, digitW, digitH, segThick, AccentCyan)
            x += digitW + spacing

            // Colon
            val dotSize = segThick
            drawCircle(AccentCyan, dotSize, Offset(x + colonW / 2, startY + digitH * 0.30f))
            drawCircle(AccentCyan, dotSize, Offset(x + colonW / 2, startY + digitH * 0.70f))
            x += colonW + spacing

            drawSevenSegDigit(m1, x, startY, digitW, digitH, segThick, AccentCyan)
            x += digitW + spacing
            drawSevenSegDigit(m2, x, startY, digitW, digitH, segThick, AccentCyan)
        }
    }
}

private fun DrawScope.drawSevenSegDigit(
    digit: Int, x: Float, y: Float, w: Float, h: Float, thick: Float, color: Color
) {
    val segs = segmentMap[digit]
    val off = DarkGray
    val halfH = h / 2f

    // Top horizontal
    drawHSeg(x + thick, y, w - 2 * thick, thick, if (segs[0]) color else off)
    // Top right vertical
    drawVSeg(x + w - thick, y + thick, halfH - 1.5f * thick, thick, if (segs[1]) color else off)
    // Bottom right vertical
    drawVSeg(x + w - thick, y + halfH + thick * 0.5f, halfH - 1.5f * thick, thick, if (segs[2]) color else off)
    // Bottom horizontal
    drawHSeg(x + thick, y + h - thick, w - 2 * thick, thick, if (segs[3]) color else off)
    // Bottom left vertical
    drawVSeg(x, y + halfH + thick * 0.5f, halfH - 1.5f * thick, thick, if (segs[4]) color else off)
    // Top left vertical
    drawVSeg(x, y + thick, halfH - 1.5f * thick, thick, if (segs[5]) color else off)
    // Middle horizontal
    drawHSeg(x + thick, y + halfH - thick / 2, w - 2 * thick, thick, if (segs[6]) color else off)
}

private fun DrawScope.drawHSeg(x: Float, y: Float, w: Float, h: Float, color: Color) {
    val path = Path().apply {
        moveTo(x + h / 2, y)
        lineTo(x + w - h / 2, y)
        lineTo(x + w, y + h / 2)
        lineTo(x + w - h / 2, y + h)
        lineTo(x + h / 2, y + h)
        lineTo(x, y + h / 2)
        close()
    }
    drawPath(path, color)
}

private fun DrawScope.drawVSeg(x: Float, y: Float, h: Float, w: Float, color: Color) {
    val path = Path().apply {
        moveTo(x + w / 2, y)
        lineTo(x + w, y + w / 2)
        lineTo(x + w, y + h - w / 2)
        lineTo(x + w / 2, y + h)
        lineTo(x, y + h - w / 2)
        lineTo(x, y + w / 2)
        close()
    }
    drawPath(path, color)
}
