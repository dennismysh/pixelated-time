package com.pixelatedtime.app.ui.clockface

import androidx.compose.runtime.Composable
import com.pixelatedtime.app.data.model.ClockFaceType
import com.pixelatedtime.app.ui.clockface.analog.AnalogClassic
import com.pixelatedtime.app.ui.clockface.analog.AnalogDots
import com.pixelatedtime.app.ui.clockface.analog.AnalogIndices
import com.pixelatedtime.app.ui.clockface.analog.AnalogMinimal
import com.pixelatedtime.app.ui.clockface.analog.AnalogRoman
import com.pixelatedtime.app.ui.clockface.digital.DigitalBinary
import com.pixelatedtime.app.ui.clockface.digital.DigitalBlocks
import com.pixelatedtime.app.ui.clockface.digital.DigitalSegments
import com.pixelatedtime.app.ui.clockface.digital.DigitalStandard
import com.pixelatedtime.app.ui.clockface.digital.DigitalWord

@Composable
fun ClockFaceRenderer(faceType: ClockFaceType, time: TimeState) {
    when (faceType) {
        ClockFaceType.ANALOG_CLASSIC -> AnalogClassic(time)
        ClockFaceType.ANALOG_MINIMAL -> AnalogMinimal(time)
        ClockFaceType.ANALOG_ROMAN -> AnalogRoman(time)
        ClockFaceType.ANALOG_DOTS -> AnalogDots(time)
        ClockFaceType.ANALOG_INDICES -> AnalogIndices(time)
        ClockFaceType.DIGITAL_STANDARD -> DigitalStandard(time)
        ClockFaceType.DIGITAL_BINARY -> DigitalBinary(time)
        ClockFaceType.DIGITAL_BLOCKS -> DigitalBlocks(time)
        ClockFaceType.DIGITAL_SEGMENTS -> DigitalSegments(time)
        ClockFaceType.DIGITAL_WORD -> DigitalWord(time)
    }
}
