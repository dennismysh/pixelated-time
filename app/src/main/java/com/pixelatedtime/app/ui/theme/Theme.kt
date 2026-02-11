package com.pixelatedtime.app.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.FontFamily

val LocalClockFontFamily = staticCompositionLocalOf { GeistMonoRegular }

@Composable
fun PixelatedTimeTheme(
    fontFamily: FontFamily = GeistMonoRegular,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalClockFontFamily provides fontFamily
    ) {
        content()
    }
}
