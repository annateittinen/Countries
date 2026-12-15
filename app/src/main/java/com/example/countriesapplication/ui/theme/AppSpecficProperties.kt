package com.example.countriesapplication.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp

@Immutable
data class AppColor(
    val background: Color,
    val onBackground: Color,
    var cardContainer: Color,
    var onCardContainer: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val regionHoverColor: Color,
)

@Immutable
data class AppTypography(
    val mainTitle: TextStyle,
    val regionTitle: TextStyle,
    val regionName: TextStyle,
    val countryNameTitle: TextStyle,
    val countryFieldValue: TextStyle,
    val countryFieldLabel: TextStyle,
)

@Immutable
data class AppShape(
    val container: RoundedCornerShape,
)

val LocalAppColor = staticCompositionLocalOf {
    AppColor(
        background = Color.Unspecified,
        onBackground = Color.Unspecified,
        cardContainer = Color.Unspecified,
        onCardContainer = Color.Unspecified,
        textPrimary = Color.Unspecified,
        textSecondary = Color.Unspecified,
        regionHoverColor = Color.Unspecified,
    )
}

val LocalAppTypography = staticCompositionLocalOf {
    AppTypography(
        mainTitle = TextStyle.Default,
        regionTitle = TextStyle.Default,
        regionName = TextStyle.Default,
        countryNameTitle = TextStyle.Default,
        countryFieldValue = TextStyle.Default,
        countryFieldLabel = TextStyle.Default,
    )
}

val LocalAppShape = staticCompositionLocalOf {
    AppShape(
        container = RoundedCornerShape(0.dp)
    )
}

