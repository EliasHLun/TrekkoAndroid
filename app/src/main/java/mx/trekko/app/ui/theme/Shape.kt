package mx.trekko.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

object TrekkoDimens {
    val ScreenHorizontalPadding = 24.dp
    val CardCornerRadius = 16.dp
    val ButtonCornerRadius = 12.dp
    val ChipCornerRadius = 10.dp
    val MinTouchTarget = 48.dp
    val SectionSpacing = 20.dp
    val ItemSpacing = 12.dp
}

val TrekkoShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(TrekkoDimens.ButtonCornerRadius),
    medium = RoundedCornerShape(TrekkoDimens.CardCornerRadius),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)