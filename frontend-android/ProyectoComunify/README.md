# ProyectoComunify (app Android)

App móvil de Comunify para los vecinos. Kotlin + Jetpack Compose + Material 3, con Hilt.

Está creada a partir del ProyectoBase de PMDM y sigue la misma arquitectura que en clase.

## Abrir el proyecto

En Android Studio: **File > Open** y elegir la carpeta `frontend-android/ProyectoComunify`, **no** la raíz del repo.

La primera vez Android Studio crea `local.properties` con la ruta de vuestro SDK. Ese archivo no se sube.

## Estructura

Todo el código está en `app/src/main/java/com/pmdm/comunify/`:

```
com.pmdm.comunify
├── ComunifyApplication.kt     clase Application con @HiltAndroidApp
├── models/                    clases de dominio (Aviso, Usuario, Gasto, DetalleGasto y sus enums)
├── data/
│   └── mocks/                 datos de prueba, una carpeta por entidad (Sprint 4)
│       ├── aviso/             AvisoMock
│       ├── detallegasto/      DetalleGastoMock
│       └── usuario/           UsuarioMock
├── di/
│   └── AppModule.kt           módulo de Hilt (@Provides de los DaoMock y Repository, Sprint 4)
└── ui/
    ├── composables/           componentes reutilizables (botones, tarjetas, chips...)
    ├── features/              una carpeta por pantalla
    │   ├── registro/          Andrea
    │   ├── principal/         Maryna
    │   ├── chats/             Lucas
    │   └── historial/         Marta
    ├── navigation/            navegación entre pantallas (Navigation Compose)
    ├── theme/                 Color.kt, Theme.kt y Type.kt (guía de estilos)
    └── views/
        └── MainActivity.kt    @AndroidEntryPoint
```

## Qué se hace en cada sprint

| Parte | Sprint 3 (07/12 – 18/12): solo UI | Sprint 4 (07/01 – 15/01): lógica |
|---|---|---|
| `ui/features/<pantalla>/` | Solo `XxxScreen.kt` con su `@Preview` | Se añaden `XxxViewModel.kt` (`@HiltViewModel`), `XxxUiState.kt` y `XxxEvent.kt` |
| Datos de la pantalla | Texto de ejemplo escrito directamente en el composable. Sin objetos ni mocks | Los datos llegan del ViewModel (objetos de `models/`) |
| `ui/theme/` | Ya está hecho: usarlo, no tocarlo | — |
| `ui/composables/` | Componentes que se repiten en varias pantallas | — |
| `ui/navigation/` | Navegación visual entre pantallas | — |
| `models/` | Ya están las clases del Sprint 2. No se usan todavía | Se usan en los ViewModel |
| `data/mocks/` | No se usa | Mocks, DaoMocks y Repository (patrón de PMDM, a acordar en el Sprint Planning) |
| `di/AppModule.kt` | No se toca | `@Provides` de los DaoMock y Repository |

**En el Sprint 3, cada pantalla es solo visual.** Ejemplo:

```kotlin
@Composable
fun HistorialScreen() {
    Column {
        Text("Historial de gastos", style = MaterialTheme.typography.headlineLarge)
        Text("Luz zonas comunes - 125,50 €")   // texto de ejemplo, en el Sprint 4 vendrá de un Gasto
    }
}
```

> Los textos escritos a mano están bien para ver cómo queda. En el Sprint 4 hay que pasarlos a `res/values/strings.xml`, como se pide en PMDM.

## Colores y tipografía

Ya están configurados según la guía de estilos de Comunify. **No pongáis colores ni tamaños de letra a mano.**

- **Colores de Material 3**: `MaterialTheme.colorScheme.primary`, `.surface`, `.onSurface`...
- **Colores de marca**: `ComunifyNavy`, `ComunifyTeal`, `ComunifyCoral`, `ComunifyHoney`, `ComunifySuccess`, `ComunifyCream`...
- **Chips de estado**: `ChipPagadoFondo` / `ChipPagadoTexto` / `ChipPagadoBorde`, y lo mismo para `Pendiente`, `Vencido` e `Info`.
- **Texto**: `MaterialTheme.typography.xxx`. La fuente es Inter. En `ui/theme/Type.kt` se indica a qué estilo de la guía corresponde cada uno.

Las previews tienen que ir envueltas en el tema para que se vean con estos colores:

```kotlin
@Preview(showBackground = true)
@Composable
fun RegistroScreenPreview() {
    ComunifyTheme {
        RegistroScreen(...)
    }
}
```

## Normas

- Cada uno trabaja solo en la carpeta de su pantalla. `ui/theme`, `ui/navigation`, `di` y los Gradle se cambian avisando al grupo.
- Los componentes que use más de una pantalla van en `ui/composables/`.
- Los `.gitkeep` sirven para que Git suba las carpetas vacías. Borradlo cuando la carpeta ya tenga archivos.
- Antes de hacer la PR, comprobad que compila: **Build > Make Project**.
