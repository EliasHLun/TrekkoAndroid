package mx.trekko.app.common.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val TrekkoColors = lightColorScheme(
    primary = Color(0xFF1B6B4A),
    onPrimary = Color.White,
    secondary = Color(0xFFE8A23A),
    onSecondary = Color(0xFF2B1B00),
    background = Color(0xFFF7F5EF),
    onBackground = Color(0xFF1D1B16),
    surface = Color.White,
    onSurface = Color(0xFF1D1B16),
    error = Color(0xFFB3261E),
    onError = Color.White
)

@Composable
fun BaselineTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TrekkoColors,
        typography = Typography(),
        content = content
    )
}
