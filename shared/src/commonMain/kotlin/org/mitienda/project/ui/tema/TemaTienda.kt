package org.mitienda.project.ui.tema

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AzulMedianoche = Color(0xFF4B8CB6)
private val AzulPetroleoClaro = Color(0xFF8CB4D3)
private val AzulCielo = Color(0xFFE2EDF7)
private val Nieve = Color(0xFFF9FFFF)
private val NaranjaAtardecer = Color(0xFFF26F41)
private val TextoPrincipal = Color(0xFF1D3347)
private val TextoSecundario = Color(0xFF5F7E98)
private val BordeSuave = Color(0xFFD5E4F0)
private val FondoOscuro = Color(0xFF2B5673)
private val ColorExito = Color(0xFF4B8CB6)
private val ColorAviso = Color(0xFFF26F41)

val EsquemaClaroTienda = lightColorScheme(
    primary = AzulMedianoche,
    onPrimary = Nieve,
    primaryContainer = AzulPetroleoClaro,
    onPrimaryContainer = TextoPrincipal,
    secondary = NaranjaAtardecer,
    onSecondary = Nieve,
    background = AzulCielo,
    onBackground = TextoPrincipal,
    surface = Nieve,
    onSurface = TextoPrincipal,
    surfaceVariant = Color(0xFFEAF4FB),
    onSurfaceVariant = TextoSecundario,
    outline = BordeSuave,
    tertiary = ColorExito,
)

val EsquemaOscuroTienda = darkColorScheme(
    primary = AzulPetroleoClaro,
    onPrimary = Color(0xFF16344A),
    primaryContainer = AzulMedianoche,
    onPrimaryContainer = Nieve,
    secondary = NaranjaAtardecer,
    onSecondary = Nieve,
    background = Color(0xFF183246),
    onBackground = Nieve,
    surface = Color(0xFF22435C),
    onSurface = Nieve,
    surfaceVariant = Color(0xFF315977),
    onSurfaceVariant = Color(0xFFD7E7F5),
    outline = Color(0xFF5E87A5),
    tertiary = AzulPetroleoClaro,
)

object ColoresTienda {
    val FondoCabecera: Color = AzulMedianoche
    val FondoBarraLateral: Color = FondoOscuro
    val FondoBloqueResaltado: Color = AzulCielo
    val FondoLogin: Color = Nieve
    val FondoGradienteSuperior: Color = AzulPetroleoClaro
    val FondoGradienteInferior: Color = AzulCielo
    val AcentoPrincipal: Color = AzulMedianoche
    val AcentoSecundario: Color = NaranjaAtardecer
    val Exito: Color = ColorExito
    val Aviso: Color = ColorAviso
    val Borde: Color = BordeSuave
}

@Composable
fun TemaTienda(
    usarTemaOscuro: Boolean = isSystemInDarkTheme(),
    contenido: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (usarTemaOscuro) EsquemaOscuroTienda else EsquemaClaroTienda,
        content = contenido,
    )
}
