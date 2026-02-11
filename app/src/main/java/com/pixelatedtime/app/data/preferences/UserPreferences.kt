package com.pixelatedtime.app.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.pixelatedtime.app.data.model.ClockFaceType
import com.pixelatedtime.app.data.model.FontChoice
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "pixelated_time_prefs")

class UserPreferences(private val context: Context) {

    private val clockFaceKey = stringPreferencesKey("clock_face")
    private val fontChoiceKey = stringPreferencesKey("font_choice")

    val clockFace: Flow<ClockFaceType> = context.dataStore.data.map { prefs ->
        val name = prefs[clockFaceKey] ?: ClockFaceType.DIGITAL_STANDARD.name
        try {
            ClockFaceType.valueOf(name)
        } catch (_: IllegalArgumentException) {
            ClockFaceType.DIGITAL_STANDARD
        }
    }

    val fontChoice: Flow<FontChoice> = context.dataStore.data.map { prefs ->
        val name = prefs[fontChoiceKey] ?: FontChoice.REGULAR.name
        try {
            FontChoice.valueOf(name)
        } catch (_: IllegalArgumentException) {
            FontChoice.REGULAR
        }
    }

    suspend fun setClockFace(face: ClockFaceType) {
        context.dataStore.edit { prefs ->
            prefs[clockFaceKey] = face.name
        }
    }

    suspend fun setFontChoice(font: FontChoice) {
        context.dataStore.edit { prefs ->
            prefs[fontChoiceKey] = font.name
        }
    }
}
