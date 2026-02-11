package com.pixelatedtime.app.ui.clockface.digital

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import com.pixelatedtime.app.ui.clockface.TimeState
import com.pixelatedtime.app.ui.theme.AccentGreen
import com.pixelatedtime.app.ui.theme.Black
import com.pixelatedtime.app.ui.theme.DimWhite
import com.pixelatedtime.app.ui.theme.MediumGray
import kotlin.math.min

// 3x5 pixel font for digits 0-9
private val blockDigits = arrayOf(
    // 0
    intArrayOf(1,1,1, 1,0,1, 1,0,1, 1,0,1, 1,1,1),
    // 1
    intArrayOf(0,1,0, 1,1,0, 0,1,0, 0,1,0, 1,1,1),
    // 2
    intArrayOf(1,1,1, 0,0,1, 1,1,1, 1,0,0, 1,1,1),
    // 3
    intArrayOf(1,1,1, 0,0,1, 1,1,1, 0,0,1, 1,1,1),
    // 4
    intArrayOf(1,0,1, 1,0,1, 1,1,1, 0,0,1, 0,0,1),
    // 5
    intArrayOf(1,1,1, 1,0,0, 1,1,1, 0,0,1, 1,1,1),
    // 6
    intArrayOf(1,1,1, 1,0,0, 1,1,1, 1,0,1, 1,1,1),
    // 7
    intArrayOf(1,1,1, 0,0,1, 0,1,0, 0,1,0, 0,1,0),
    // 8
    intArrayOf(1,1,1, 1,0,1, 1,1,1, 1,0,1, 1,1,1),
    // 9
    intArrayOf(1,1,1, 1,0,1, 1,1,1, 0,0,1, 1,1,1),
)

private val colonPattern = intArrayOf(0, 1, 0, 1, 0)

@Composable
fun DigitalBlocks(time: TimeState) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Layout: H H : M M  with seconds below
            val cellSize = min(w / 20f, h / 12f)
            val gap = cellSize * 0.2f

            val digitW = 3 * (cellSize + gap)
            val colonW = cellSize + gap
            val totalW = 4 * digitW + colonW
            val totalH = 5 * (cellSize + gap)

            val startX = (w - totalW) / 2f
            val startY = (h - totalH) / 2f - cellSize * 1.5f

            val h1 = time.hour / 10
            val h2 = time.hour % 10
            val m1 = time.minute / 10
            val m2 = time.minute % 10

            fun drawDigit(digit: Int, ox: Float, oy: Float, color: androidx.compose.ui.graphics.Color) {
                val pattern = blockDigits[digit]
                for (row in 0 until 5) {
                    for (col in 0 until 3) {
                        val isOn = pattern[row * 3 + col] == 1
                        drawRect(
                            color = if (isOn) color else MediumGray,
                            topLeft = Offset(ox + col * (cellSize + gap), oy + row * (cellSize + gap)),
                            size = Size(cellSize, cellSize)
                        )
                    }
                }
            }

            fun drawColon(ox: Float, oy: Float) {
                for (row in 0 until 5) {
                    val isOn = colonPattern[row] == 1
                    drawRect(
                        color = if (isOn) AccentGreen else Black,
                        topLeft = Offset(ox, oy + row * (cellSize + gap)),
                        size = Size(cellSize, cellSize)
                    )
                }
            }

            var x = startX
            drawDigit(h1, x, startY, AccentGreen)
            x += digitW
            drawDigit(h2, x, startY, AccentGreen)
            x += digitW
            drawColon(x, startY)
            x += colonW
            drawDigit(m1, x, startY, AccentGreen)
            x += digitW
            drawDigit(m2, x, startY, AccentGreen)

            // Seconds below
            val s1 = time.second / 10
            val s2 = time.second % 10
            val secCellSize = cellSize * 0.6f
            val secGap = secCellSize * 0.2f
            val secDigitW = 3 * (secCellSize + secGap)
            val secTotalW = 2 * secDigitW + secGap
            val secStartX = (w - secTotalW) / 2f
            val secStartY = startY + totalH + cellSize

            fun drawSmallDigit(digit: Int, ox: Float, oy: Float) {
                val pattern = blockDigits[digit]
                for (row in 0 until 5) {
                    for (col in 0 until 3) {
                        val isOn = pattern[row * 3 + col] == 1
                        drawRect(
                            color = if (isOn) DimWhite else MediumGray,
                            topLeft = Offset(ox + col * (secCellSize + secGap), oy + row * (secCellSize + secGap)),
                            size = Size(secCellSize, secCellSize)
                        )
                    }
                }
            }

            drawSmallDigit(s1, secStartX, secStartY)
            drawSmallDigit(s2, secStartX + secDigitW + secGap, secStartY)
        }
    }
}
