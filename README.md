# TimeFlow — Kotlin Jetpack Compose

Aplicación móvil para control de tiempo en presentaciones.

## Equipo de trabajo

| Integrante | GitHub | Correo Uniandes |
|---|---|---|
| Harold Andres Bartolo Moscoso | [habartolom](https://github.com/habartolom) | h.bartolo@uniandes.edu.co |
| Sergio Fernando Barrera Molano | [sfbarrera](https://github.com/sfbarrera) | sf.barreram1@uniandes.edu.co |

## Estructura del Proyecto

```
TimeFlow/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/timeflow/app/
│       │   ├── MainActivity.kt
│       │   ├── data/
│       │   │   └── Models.kt                 # Modelos de datos
│       │   ├── navigation/
│       │   │   └── NavGraph.kt                # Rutas y NavHost
│       │   └── ui/
│       │       ├── components/
│       │       │   └── Components.kt          # Componentes reutilizables
│       │       ├── screens/
│       │       │   ├── WelcomeScreen.kt       # Pantalla de bienvenida
│       │       │   ├── HomeScreen.kt          # Dashboard principal
│       │       │   ├── CreationSteps.kt       # 6 pasos de creación
│       │       │   └── TimerScreens.kt        # Countdown, Timer, Alertas, Resumen
│       │       └── theme/
│       │           ├── Color.kt               # Paleta de colores
│       │           └── Theme.kt               # Material Theme
│       └── res/
│           └── values/
│               ├── colors.xml
│               ├── strings.xml
│               └── themes.xml
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── gradle/wrapper/
    └── gradle-wrapper.properties
```

## Pantallas Implementadas (13 total)

| # | Pantalla | Archivo | Descripción |
|---|----------|---------|-------------|
| 1 | Welcome | WelcomeScreen.kt | Onboarding con logo y CTA |
| 2 | Home | HomeScreen.kt | Dashboard con stats y sesiones |
| 3 | Paso 1 | CreationSteps.kt | Nombre de presentación |
| 4 | Paso 2 | CreationSteps.kt | Duración total con presets |
| 5 | Paso 3 | CreationSteps.kt | Definir secciones |
| 6 | Paso 4 | CreationSteps.kt | Tiempo por sección (+/-) |
| 7 | Paso 5 | CreationSteps.kt | Alertas (toggles + radio) |
| 8 | Paso 6 | CreationSteps.kt | Confirmación y resumen |
| 9 | Countdown | TimerScreens.kt | Cuenta regresiva 3-2-1 |
| 10 | Timer | TimerScreens.kt | Timer circular activo |
| 11 | Vibración | TimerScreens.kt | Alerta de vibración 80% |
| 12 | Cambio | TimerScreens.kt | Transición entre secciones |
| 13 | Resumen | TimerScreens.kt | Resultados con gráfica |

## Tecnologías

- **Kotlin** 1.9.22
- **Jetpack Compose** (BOM 2024.01)
- **Material 3** (Material Design 3)
- **Navigation Compose** 2.7.6
- **Android SDK** min 26, target 34

## Cómo abrir

1. Abrir **Android Studio** (Hedgehog o superior)
2. File → Open → Seleccionar carpeta `TimeFlow/`
3. Esperar sincronización de Gradle
4. Run → app (en emulador o dispositivo)

## Paleta de Colores

| Color | Hex | Uso |
|-------|-----|-----|
| Navy | #0A1F44 | Primario, botones, headers |
| Navy Dark | #06132B | Fondos modo presentación |
| White | #FFFFFF | Fondos generales |
| Background | #F8F9FB | Fondo sutil |
| Gray Border | #E2E8F0 | Bordes, dividers |
| Gray Text | #94A3B8 | Texto terciario |
| Text Primary | #1E293B | Texto principal |
| Text Secondary | #64748B | Texto secundario |

## Componentes Reutilizables

- `TFPrimaryButton` — Botón navy lleno
- `TFSecondaryButton` — Botón outlined
- `TFDarkButton` — Botón para modo oscuro
- `TFTopBar` — Header con back
- `TFBottomBar` — Navegación inferior (4 tabs)
- `StepDots` — Indicador de pasos
- `StatCard` — Tarjeta de estadística
- `SessionCard` — Tarjeta de sesión reciente
- `SectionPill` — Breadcrumb de sección
