package com.anthrasync.sitaafaceliveness.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun FaceLivenessTheme(content: @Composable () -> Unit) {

    val colorScheme = darkColorScheme(
        background = DarkBackground,
        surface = CardBackground,
        primary = PrimaryGreen
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}