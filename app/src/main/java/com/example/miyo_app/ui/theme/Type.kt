package com.example.miyo_app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.miyo_app.R

// Set of Material typography styles to start with
val SamsungFont = FontFamily(
    //Estilo regular
    Font(R.font.samsung_regular, FontWeight.Normal),
    ///Estilo medio
    Font(R.font.samsung_medium, FontWeight.Medium),
    //Estilo Bold
    Font(R.font.samsung_bold, FontWeight.Bold),
    //Estilo Light
    Font(R.font.samsung_light, FontWeight.Light),
    //Estilo Thin
    Font(R.font.samsung_thin, FontWeight.Thin),
)
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = SamsungFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),

    titleLarge = TextStyle(
        fontFamily = SamsungFont,
        fontWeight = FontWeight.Bold,
        fontSize = 30.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    )

)

