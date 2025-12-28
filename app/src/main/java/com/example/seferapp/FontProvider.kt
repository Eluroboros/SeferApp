package com.example.seferapp

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.seferapp.R

enum class EsotericFont(val label: String, val fontResId: Int) {
    Hebrew("Hebreo Estándar", R.font.hebrew_standard),
    Melachim("Melachim", R.font.melachim),
    Celestial("Celestial", R.font.celestial),
    PassingTheRiver("Passing the River", R.font.passing_river)
}

object FontProvider {
    fun getFontFamily(font: EsotericFont): FontFamily {
        return FontFamily(
            Font(font.fontResId, FontWeight.Normal)
        )
    }
}
