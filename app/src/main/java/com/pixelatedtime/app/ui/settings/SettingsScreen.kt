package com.pixelatedtime.app.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pixelatedtime.app.data.model.ClockCategory
import com.pixelatedtime.app.data.model.ClockFaceType
import com.pixelatedtime.app.data.model.FontChoice
import com.pixelatedtime.app.ui.theme.AccentGreen
import com.pixelatedtime.app.ui.theme.Black
import com.pixelatedtime.app.ui.theme.DarkGray
import com.pixelatedtime.app.ui.theme.DimWhite
import com.pixelatedtime.app.ui.theme.GeistMonoRegular
import com.pixelatedtime.app.ui.theme.LocalClockFontFamily
import com.pixelatedtime.app.ui.theme.MediumGray
import com.pixelatedtime.app.ui.theme.White
import com.pixelatedtime.app.ui.theme.fontFamilyFor

@Composable
fun SettingsScreen(
    selectedFace: ClockFaceType,
    selectedFont: FontChoice,
    onFaceSelected: (ClockFaceType) -> Unit,
    onFontSelected: (FontChoice) -> Unit,
    onBack: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "SETTINGS",
            fontFamily = GeistMonoRegular,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = AccentGreen,
            letterSpacing = 3.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Clock Face section
        SectionHeader("CLOCK FACE")
        Spacer(modifier = Modifier.height(8.dp))

        // Analog faces
        CategoryLabel("Analog")
        ClockFaceType.analogFaces().forEach { face ->
            FaceOption(
                name = face.displayName,
                description = face.description,
                isSelected = face == selectedFace,
                onClick = { onFaceSelected(face) }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Digital faces
        CategoryLabel("Digital")
        ClockFaceType.digitalFaces().forEach { face ->
            FaceOption(
                name = face.displayName,
                description = face.description,
                isSelected = face == selectedFace,
                onClick = { onFaceSelected(face) }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Font section
        SectionHeader("FONT STYLE")
        Spacer(modifier = Modifier.height(8.dp))

        // Geist Mono weights
        CategoryLabel("Geist Mono")
        FontChoice.monoFonts().forEach { font ->
            FontOption(
                font = font,
                isSelected = font == selectedFont,
                onClick = { onFontSelected(font) }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Geist Pixel variants
        CategoryLabel("Geist Pixel")
        FontChoice.pixelFonts().forEach { font ->
            FontOption(
                font = font,
                isSelected = font == selectedFont,
                onClick = { onFontSelected(font) }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Back button
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(DarkGray)
                .clickable { onBack() }
                .padding(horizontal = 24.dp, vertical = 10.dp)
        ) {
            Text(
                text = "DONE",
                fontFamily = GeistMonoRegular,
                fontSize = 13.sp,
                color = AccentGreen,
                letterSpacing = 2.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun SectionHeader(text: String) {
    Text(
        text = text,
        fontFamily = GeistMonoRegular,
        fontSize = 11.sp,
        color = DimWhite,
        letterSpacing = 2.sp,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Start
    )
}

@Composable
private fun CategoryLabel(text: String) {
    Text(
        text = text,
        fontFamily = GeistMonoRegular,
        fontSize = 10.sp,
        color = DimWhite,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 2.dp)
    )
}

@Composable
private fun FaceOption(
    name: String,
    description: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(if (isSelected) DarkGray else Black)
            .clickable { onClick() }
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = name,
                fontFamily = GeistMonoRegular,
                fontSize = 13.sp,
                color = if (isSelected) AccentGreen else White
            )
            Text(
                text = description,
                fontFamily = GeistMonoRegular,
                fontSize = 9.sp,
                color = DimWhite
            )
        }
        if (isSelected) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(AccentGreen)
            )
        }
    }
}

@Composable
private fun FontOption(
    font: FontChoice,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val ff = fontFamilyFor(font)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(if (isSelected) DarkGray else Black)
            .clickable { onClick() }
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = font.displayName,
                fontFamily = ff,
                fontSize = 13.sp,
                color = if (isSelected) AccentGreen else White
            )
            Text(
                text = "01:23:45",
                fontFamily = ff,
                fontSize = 11.sp,
                color = DimWhite
            )
        }
        if (isSelected) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(AccentGreen)
            )
        }
    }
}
