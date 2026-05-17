package com.example.janaushadhi.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val GreenPrimary = Color(0xFF2E7D32)
val GreenLight = Color(0xFFA5D6A7)

val DarkBackground = Color(0xFF121212)
val DarkCard = Color(0xFF1E1E1E)

val LightBackground = Color(0xFFF1FFF3)

private val DarkColors = darkColorScheme(

    primary = GreenPrimary,
    secondary = GreenLight,
    background = DarkBackground,
    surface = DarkCard

)

private val LightColors = lightColorScheme(

    primary = GreenPrimary,
    secondary = GreenLight,
    background = LightBackground,
    surface = Color.White

)

@Composable
fun JanAushadhiTheme(

    darkTheme: Boolean,

    content: @Composable () -> Unit

) {

    MaterialTheme(

        colorScheme = if (darkTheme)
            DarkColors
        else
            LightColors,

        content = content

    )

}