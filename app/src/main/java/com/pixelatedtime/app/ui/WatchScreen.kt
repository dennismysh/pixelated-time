package com.pixelatedtime.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import com.pixelatedtime.app.data.model.ClockFaceType
import com.pixelatedtime.app.ui.clockface.ClockFaceRenderer
import com.pixelatedtime.app.ui.clockface.rememberTimeState
import com.pixelatedtime.app.ui.theme.Black

@Composable
fun WatchScreen(
    faceType: ClockFaceType,
    onLongPress: () -> Unit
) {
    val time = rememberTimeState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
            .pointerInput(Unit) {
                detectTapGestures(
                    onLongPress = { onLongPress() }
                )
            }
    ) {
        ClockFaceRenderer(faceType = faceType, time = time)
    }
}
