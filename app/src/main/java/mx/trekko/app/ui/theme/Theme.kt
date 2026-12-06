package mx.trekko.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val TrekkoLightColorScheme = lightColorScheme(
    primary = AzulProfundo,
    onPrimary = Color.White,
    primaryContainer = ContenedorPrimarioClaro,
    onPrimaryContainer = AzulProfundo,
    secondary = VerdeAventuraAccesible,
    onSecondary = Color.White,
    secondaryContainer = ContenedorSecundarioClaro,
    onSecondaryContainer = AzulProfundo,
    tertiary = TerracotaOscuro,
    onTertiary = Color.White,
    tertiaryContainer = ContenedorTerciarioClaro,
    onTertiaryContainer = TextoPrincipalClaro,
    background = BlancoHueso,
    onBackground = TextoPrincipalClaro,
    surface = SuperficieClara,
    onSurface = TextoPrincipalClaro,
    surfaceVariant = SuperficieVarianteClara,
    onSurfaceVariant = TextoSecundarioClaro,
    outline = BordeClaro,
    error = ErrorRojo,
    onError = Color.White,
    errorContainer = ErrorContenedorClaro,
    onErrorContainer = ErrorRojo
)

private val TrekkoDarkColorScheme = darkColorScheme(
    primary = VerdeAventura,
    onPrimary = Color(0xFF002114),
    primaryContainer = AzulProfundoClaro,
    onPrimaryContainer = TextoPrincipalOscuro,
    secondary = Terracota,
    onSecondary = Color(0xFF2E1600),
    secondaryContainer = SuperficieVarianteOscura,
    onSecondaryContainer = TextoPrincipalOscuro,
    tertiary = Terracota,
    onTertiary = Color(0xFF2E1600),
    background = FondoOscuro,
    onBackground = TextoPrincipalOscuro,
    surface = SuperficieOscura,
    onSurface = TextoPrincipalOscuro,
    surfaceVariant = SuperficieVarianteOscura,
    onSurfaceVariant = TextoSecundarioOscuro,
    outline = BordeOscuro,
    error = ErrorOscuro,
    onError = Color(0xFF601410),
    errorContainer = ErrorContenedorOscuro,
    onErrorContainer = ErrorOscuro
)

@Composable
fun TrekkoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> TrekkoDarkColorScheme
        else -> TrekkoLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = TrekkoTypography,
        shapes = TrekkoShapes,
        content = content
    )
}