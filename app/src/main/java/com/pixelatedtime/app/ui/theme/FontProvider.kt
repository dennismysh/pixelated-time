package com.pixelatedtime.app.ui.theme

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.pixelatedtime.app.R
import com.pixelatedtime.app.data.model.FontChoice

val GeistMonoThin = FontFamily(Font(R.font.geist_mono_thin, FontWeight.Thin))
val GeistMonoUltraLight = FontFamily(Font(R.font.geist_mono_ultralight, FontWeight.ExtraLight))
val GeistMonoLight = FontFamily(Font(R.font.geist_mono_light, FontWeight.Light))
val GeistMonoRegular = FontFamily(Font(R.font.geist_mono_regular, FontWeight.Normal))
val GeistMonoMedium = FontFamily(Font(R.font.geist_mono_medium, FontWeight.Medium))
val GeistMonoSemiBold = FontFamily(Font(R.font.geist_mono_semibold, FontWeight.SemiBold))
val GeistMonoBold = FontFamily(Font(R.font.geist_mono_bold, FontWeight.Bold))
val GeistMonoBlack = FontFamily(Font(R.font.geist_mono_black, FontWeight.Black))
val GeistMonoUltraBlack = FontFamily(Font(R.font.geist_mono_ultrablack, FontWeight.ExtraBold))

// Geist Pixel variants
val GeistPixelSquare = FontFamily(Font(R.font.geist_pixel_square, FontWeight.Normal))
val GeistPixelGrid = FontFamily(Font(R.font.geist_pixel_grid, FontWeight.Normal))
val GeistPixelCircle = FontFamily(Font(R.font.geist_pixel_circle, FontWeight.Normal))
val GeistPixelTriangle = FontFamily(Font(R.font.geist_pixel_triangle, FontWeight.Normal))
val GeistPixelLine = FontFamily(Font(R.font.geist_pixel_line, FontWeight.Normal))

val GeistMonoFull = FontFamily(
    Font(R.font.geist_mono_thin, FontWeight.Thin),
    Font(R.font.geist_mono_ultralight, FontWeight.ExtraLight),
    Font(R.font.geist_mono_light, FontWeight.Light),
    Font(R.font.geist_mono_regular, FontWeight.Normal),
    Font(R.font.geist_mono_medium, FontWeight.Medium),
    Font(R.font.geist_mono_semibold, FontWeight.SemiBold),
    Font(R.font.geist_mono_bold, FontWeight.Bold),
    Font(R.font.geist_mono_black, FontWeight.Black),
    Font(R.font.geist_mono_ultrablack, FontWeight.ExtraBold),
)

fun fontFamilyFor(choice: FontChoice): FontFamily = when (choice) {
    FontChoice.THIN -> GeistMonoThin
    FontChoice.ULTRA_LIGHT -> GeistMonoUltraLight
    FontChoice.LIGHT -> GeistMonoLight
    FontChoice.REGULAR -> GeistMonoRegular
    FontChoice.MEDIUM -> GeistMonoMedium
    FontChoice.SEMI_BOLD -> GeistMonoSemiBold
    FontChoice.BOLD -> GeistMonoBold
    FontChoice.BLACK -> GeistMonoBlack
    FontChoice.ULTRA_BLACK -> GeistMonoUltraBlack
    FontChoice.PIXEL_SQUARE -> GeistPixelSquare
    FontChoice.PIXEL_GRID -> GeistPixelGrid
    FontChoice.PIXEL_CIRCLE -> GeistPixelCircle
    FontChoice.PIXEL_TRIANGLE -> GeistPixelTriangle
    FontChoice.PIXEL_LINE -> GeistPixelLine
}
