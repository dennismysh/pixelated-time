package com.pixelatedtime.app.data.model

enum class ClockCategory {
    ANALOG,
    DIGITAL
}

enum class ClockFaceType(
    val displayName: String,
    val category: ClockCategory,
    val description: String
) {
    // Analog faces
    ANALOG_CLASSIC("Classic", ClockCategory.ANALOG, "Traditional clock with hour markers and three hands"),
    ANALOG_MINIMAL("Minimal", ClockCategory.ANALOG, "Clean face with only hour and minute hands"),
    ANALOG_ROMAN("Roman", ClockCategory.ANALOG, "Roman numeral markers at each hour"),
    ANALOG_DOTS("Dots", ClockCategory.ANALOG, "Dot markers at each hour position"),
    ANALOG_INDICES("Indices", ClockCategory.ANALOG, "Tick marks at minute and hour positions"),

    // Digital faces
    DIGITAL_STANDARD("Standard", ClockCategory.DIGITAL, "Clean digital time display"),
    DIGITAL_BINARY("Binary", ClockCategory.DIGITAL, "Time displayed in binary columns"),
    DIGITAL_BLOCKS("Blocks", ClockCategory.DIGITAL, "Blocky pixel-art style digits"),
    DIGITAL_SEGMENTS("Segments", ClockCategory.DIGITAL, "Seven-segment display style"),
    DIGITAL_WORD("Word Clock", ClockCategory.DIGITAL, "Time spelled out in words");

    companion object {
        fun analogFaces() = entries.filter { it.category == ClockCategory.ANALOG }
        fun digitalFaces() = entries.filter { it.category == ClockCategory.DIGITAL }
    }
}
