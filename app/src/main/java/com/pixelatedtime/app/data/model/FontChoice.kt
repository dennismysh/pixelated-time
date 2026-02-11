package com.pixelatedtime.app.data.model

enum class FontFamily { MONO, PIXEL }

enum class FontChoice(val displayName: String, val family: FontFamily) {
    // Geist Mono weights
    THIN("Geist Mono Thin", FontFamily.MONO),
    ULTRA_LIGHT("Geist Mono UltraLight", FontFamily.MONO),
    LIGHT("Geist Mono Light", FontFamily.MONO),
    REGULAR("Geist Mono Regular", FontFamily.MONO),
    MEDIUM("Geist Mono Medium", FontFamily.MONO),
    SEMI_BOLD("Geist Mono SemiBold", FontFamily.MONO),
    BOLD("Geist Mono Bold", FontFamily.MONO),
    BLACK("Geist Mono Black", FontFamily.MONO),
    ULTRA_BLACK("Geist Mono UltraBlack", FontFamily.MONO),

    // Geist Pixel variants
    PIXEL_SQUARE("Geist Pixel Square", FontFamily.PIXEL),
    PIXEL_GRID("Geist Pixel Grid", FontFamily.PIXEL),
    PIXEL_CIRCLE("Geist Pixel Circle", FontFamily.PIXEL),
    PIXEL_TRIANGLE("Geist Pixel Triangle", FontFamily.PIXEL),
    PIXEL_LINE("Geist Pixel Line", FontFamily.PIXEL);

    companion object {
        fun monoFonts() = entries.filter { it.family == FontFamily.MONO }
        fun pixelFonts() = entries.filter { it.family == FontFamily.PIXEL }
    }
}
