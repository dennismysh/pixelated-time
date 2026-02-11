package com.pixelatedtime.app.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.pixelatedtime.app.data.model.ClockFaceType
import com.pixelatedtime.app.data.model.FontChoice
import com.pixelatedtime.app.data.preferences.UserPreferences
import com.pixelatedtime.app.ui.settings.SettingsScreen
import com.pixelatedtime.app.ui.theme.PixelatedTimeTheme
import com.pixelatedtime.app.ui.theme.fontFamilyFor
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = UserPreferences(applicationContext)

        setContent {
            PixelatedTimeApp(prefs)
        }
    }
}

@Composable
private fun PixelatedTimeApp(prefs: UserPreferences) {
    val scope = rememberCoroutineScope()
    val clockFace by prefs.clockFace.collectAsState(initial = ClockFaceType.DIGITAL_STANDARD)
    val fontChoice by prefs.fontChoice.collectAsState(initial = FontChoice.REGULAR)
    var showSettings by remember { mutableStateOf(false) }

    PixelatedTimeTheme(fontFamily = fontFamilyFor(fontChoice)) {
        if (showSettings) {
            SettingsScreen(
                selectedFace = clockFace,
                selectedFont = fontChoice,
                onFaceSelected = { face ->
                    scope.launch { prefs.setClockFace(face) }
                },
                onFontSelected = { font ->
                    scope.launch { prefs.setFontChoice(font) }
                },
                onBack = { showSettings = false }
            )
        } else {
            WatchScreen(
                faceType = clockFace,
                onLongPress = { showSettings = true }
            )
        }
    }
}
