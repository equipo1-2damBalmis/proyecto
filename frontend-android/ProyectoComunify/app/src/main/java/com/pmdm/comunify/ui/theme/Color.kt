package com.pmdm.comunify.ui.theme

import androidx.compose.ui.graphics.Color

// ============================================================
// Paleta de Comunify (guía de estilos "Civic Haven")
// ============================================================

// ---------- Roles de Material 3 (tema claro) ----------
// Se usan a través de MaterialTheme.colorScheme.xxx (ver Theme.kt)

val Primary = Color(0xFF00626A)
val OnPrimary = Color(0xFFFFFFFF)
val PrimaryContainer = Color(0xFF0E7C86)
val OnPrimaryContainer = Color(0xFFDDFBFF)
val InversePrimary = Color(0xFF7CD4DF)

val Secondary = Color(0xFF46617D)
val OnSecondary = Color(0xFFFFFFFF)
val SecondaryContainer = Color(0xFFC1DDFE)
val OnSecondaryContainer = Color(0xFF46617E)

val Tertiary = Color(0xFFA52A1D)
val OnTertiary = Color(0xFFFFFFFF)
val TertiaryContainer = Color(0xFFC74232)
val OnTertiaryContainer = Color(0xFFFFF3F1)

val Error = Color(0xFFBA1A1A)
val OnError = Color(0xFFFFFFFF)
val ErrorContainer = Color(0xFFFFDAD6)
val OnErrorContainer = Color(0xFF93000A)

val Background = Color(0xFFFCF9F2)
val OnBackground = Color(0xFF1C1C18)

val Surface = Color(0xFFFCF9F2)
val OnSurface = Color(0xFF1C1C18)
val SurfaceVariant = Color(0xFFE5E2DB)
val OnSurfaceVariant = Color(0xFF3E494A)
val SurfaceTint = Color(0xFF006972)
val SurfaceDim = Color(0xFFDCDAD3)
val SurfaceBright = Color(0xFFFCF9F2)
val SurfaceContainerLowest = Color(0xFFFFFFFF)
val SurfaceContainerLow = Color(0xFFF6F3EC)
val SurfaceContainer = Color(0xFFF1EEE7)
val SurfaceContainerHigh = Color(0xFFEBE8E1)
val SurfaceContainerHighest = Color(0xFFE5E2DB)

val InverseSurface = Color(0xFF31312C)
val InverseOnSurface = Color(0xFFF3F0E9)

val Outline = Color(0xFF6E797A)
val OutlineVariant = Color(0xFFBDC9CA)

// ---------- Colores de marca (no son roles de Material 3) ----------
// Se usan directamente: Text(color = ComunifyNavy)

val ComunifyTeal = Color(0xFF0E7C86)         // botón principal, navegación activa, totales
val ComunifyTealPressed = Color(0xFF0B636B)  // botón principal pulsado
val ComunifyNavy = Color(0xFF12304A)         // texto principal, barras, datos destacados
val ComunifyCoral = Color(0xFFFF6B57)        // incidencias, pagos vencidos, avisos urgentes
val ComunifyHoney = Color(0xFFF5B83D)        // pendientes, reservas, advertencias
val ComunifySuccess = Color(0xFF2E9E6B)      // pagos confirmados, incidencias resueltas

// Fondos y bordes
val ComunifyCream = Color(0xFFF6F3EC)        // fondo base de las pantallas
val ComunifyCard = Color(0xFFFFFFFF)         // tarjetas y diálogos
val ComunifyWell = Color(0xFFEFEAE0)         // subsecciones, separadores de lista
val ComunifyBorder = Color(0xFFE4DED4)       // borde de tarjetas
val ComunifyBorderStrong = Color(0xFFD8D1C5) // borde de campos de texto y desplegables

// Texto
val ComunifyTextPrimary = Color(0xFF12304A)
val ComunifyTextSecondary = Color(0xFF4A6072)

// Chips de estado (fondo / texto / borde)
val ChipPagadoFondo = Color(0xFFE7F6EE)
val ChipPagadoTexto = Color(0xFF2E9E6B)
val ChipPagadoBorde = Color(0xFFBEE8D2)

val ChipPendienteFondo = Color(0xFFFEF7EA)
val ChipPendienteTexto = Color(0xFFB27C17)
val ChipPendienteBorde = Color(0xFFF9E2B5)

val ChipVencidoFondo = Color(0xFFFFEFEF)
val ChipVencidoTexto = Color(0xFFD93824)
val ChipVencidoBorde = Color(0xFFFFC7C0)

val ChipInfoFondo = Color(0xFFEFEAE0)
val ChipInfoTexto = Color(0xFF12304A)
val ChipInfoBorde = Color(0xFFE4DED4)
