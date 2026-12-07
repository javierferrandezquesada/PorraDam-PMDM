# PorraDAM

Aplicación Android desarrollada en **Kotlin** con **Jetpack Compose** y **Material 3** para gestionar una *porra* de fútbol entre compañeros de clase: cada participante pronostica los resultados de los partidos de cada jornada, consulta los resultados oficiales con los puntos obtenidos y compite en una clasificación común.

> Entrega de los **Temas 2 y 3** del módulo **Programación Multimedia y Dispositivos Móviles (PMDM, 0489)** — 2º DAM.

---

## Índice

1. [Descripción del proyecto](#1-descripción-del-proyecto)
2. [Stack técnico y versiones](#2-stack-técnico-y-versiones)
3. [Arquitectura y estructura de carpetas](#3-arquitectura-y-estructura-de-carpetas)
4. [Funcionalidades y cobertura de la rúbrica](#4-funcionalidades-y-cobertura-de-la-rúbrica)
5. [Plan de hitos y versiones Git](#5-plan-de-hitos-y-versiones-git)
6. [Configuración y ejecución](#6-configuración-y-ejecución)

---

## 1. Descripción del proyecto

PorraDAM simula una porra de LaLiga para un grupo de clase. Todos los datos son **locales y de prueba**: no hay backend, base de datos ni conexión a red (ver [apartado 4](#4-funcionalidades-y-cobertura-de-la-rúbrica)).

### Pantallas

| Pantalla | Archivo | Qué hace |
|---|---|---|
| **Bienvenida** | `screens/PantallaBienvenida.kt` | Formulario de entrada con *alias* y *código de grupo*. Al pulsar «Entrar en la porra» se guardan el alias y el grupo en el `SesionViewModel` y se muestra la pantalla principal. |
| **Jornada** | `screens/Jornada.kt` | Lista de los partidos de la jornada (una sola jornada de prueba). Permite subir/bajar los goles de cada equipo, borrar un pronóstico o todos y «guardar» los pronósticos (solo cambia el estado visual del botón; no persiste). |
| **Resultados** | `screens/Resultados.kt` | Resultados oficiales de cada partido frente al pronóstico del usuario, con los puntos obtenidos (verde si se acierta, rojo si no) y el total de la jornada. |
| **Clasificación** | `screens/Clasificacion.kt` | Ranking de participantes cargado desde `assets/participantes.json`, con el usuario actual destacado. Incluye búsqueda por nombre, filtro *Todos / Top 3*, edición del propio alias mediante `AlertDialog` y borrado de participantes. |
| **Perfil** | `screens/Perfil.kt` | Muestra el alias y el grupo del usuario y permite editarlos con un formulario validado. El alias se comparte con Jornada y Clasificación a través del `SesionViewModel`. |

Las cuatro últimas pantallas comparten un `Scaffold` con barra superior (`PorraTopAppBar`) y barra de navegación inferior (`PorraNavigationBar`), sobre un fondo de imagen común (`Background`).

---

## 2. Stack técnico y versiones

Versiones tomadas de `gradle/libs.versions.toml`, `app/build.gradle.kts` y `gradle/wrapper/gradle-wrapper.properties`.

### Compilación

| Herramienta | Versión |
|---|---|
| Gradle (wrapper) | 9.6.0 |
| Android Gradle Plugin (AGP) | 9.4.1 |
| Kotlin (plugin `org.jetbrains.kotlin.plugin.compose`) | 2.2.10 |
| JVM del daemon de Gradle (`gradle-daemon-jvm.properties`, aprovisionada con *foojay*) | 25 |
| `sourceCompatibility` / `targetCompatibility` | Java 11 |
| `compileSdk` / `targetSdk` | 37 |
| `minSdk` | 24 |
| `namespace` / `applicationId` | `com.example.porradam` |

### Librerías de la aplicación

| Librería | Versión |
|---|---|
| Compose BOM (`androidx.compose:compose-bom`) | 2026.02.01 |
| Compose UI, UI Graphics, UI Tooling Preview | gestionadas por el BOM |
| Material 3 (`androidx.compose.material3`) | gestionada por el BOM |
| Material Icons Extended | gestionada por el BOM (declarada directamente en `app/build.gradle.kts`, fuera del catálogo) |
| `androidx.activity:activity-compose` | 1.13.0 |
| `androidx.core:core-ktx` | 1.19.1 |
| `androidx.lifecycle:lifecycle-runtime-ktx` | 2.11.0 |
| `androidx.lifecycle:lifecycle-viewmodel-compose` | 2.11.0 |
| `org.json` (lectura del JSON de *assets*) | incluida en el SDK de Android |

### Testing

| Librería | Versión |
|---|---|
| JUnit 4 | 4.13.2 |
| AndroidX Test Ext JUnit | 1.3.0 |
| Espresso Core | 3.7.0 |
| Compose UI Test JUnit4 / UI Test Manifest | gestionadas por el BOM |

### Tecnologías del temario aún no incorporadas

Las siguientes piezas **no están en el proyecto** todavía (no aparecen en el catálogo ni en las dependencias): **Navigation 3**, **Room + KSP**, **DataStore Preferences**, **Retrofit**, **kotlinx-serialization**, **Firebase** y **Supabase**.

---

## 3. Arquitectura y estructura de carpetas

### Árbol de directorios

```text
PorraDamNueva/
├── build.gradle.kts                 # Plugins a nivel de proyecto
├── settings.gradle.kts              # Repositorios y módulo :app
├── gradle/
│   ├── libs.versions.toml           # Catálogo de versiones
│   ├── gradle-daemon-jvm.properties # JDK 25 para el daemon
│   └── wrapper/                     # Gradle 9.6.0
└── app/
    ├── build.gradle.kts
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml
        │   ├── assets/
        │   │   └── participantes.json        # Datos de la clasificación
        │   ├── java/com/example/porradam/
        │   │   ├── MainActivity.kt           # setContent { PorraDamTheme { PorraApp() } }
        │   │   ├── data/
        │   │   │   ├── PorraDePrueba.kt      # data classes + object con datos de prueba
        │   │   │   └── ParticipantesJson.kt  # leerParticipantes(Context)
        │   │   ├── navigation/
        │   │   │   ├── PorraApp.kt           # SesionViewModel + raíz de la app
        │   │   │   ├── PantallaPrincipal.kt  # Scaffold con barras y cambio de pestaña
        │   │   │   └── Pestanas.kt           # enum de pestañas (título + icono)
        │   │   ├── screens/
        │   │   │   ├── PantallaBienvenida.kt
        │   │   │   ├── Jornada.kt            # JornadaViewModel + UI
        │   │   │   ├── Resultados.kt         # ResultadosViewModel + UI
        │   │   │   ├── Clasificacion.kt      # ClasificacionViewModel + UI
        │   │   │   └── Perfil.kt
        │   │   └── ui/theme/
        │   │       ├── Color.kt, Theme.kt, Type.kt   # Tema, MintGreen, fuentes
        │   │       └── components/
        │   │           ├── Background.kt          # Fondo con imagen y degradado
        │   │           ├── Partido.kt             # Tarjeta de partido con marcador editable
        │   │           └── PorraHeaderFooter.kt   # PorraTopAppBar y PorraNavigationBar
        │   └── res/
        │       ├── drawable-nodpi/   # Escudos de los equipos y fondo
        │       ├── font/             # Montserrat, Host Grotesk, Boldonse
        │       └── values/           # strings.xml, colors.xml, themes.xml
        ├── test/                     # ExampleUnitTest (plantilla)
        └── androidTest/              # ExampleInstrumentedTest (plantilla)
```

### Capas actuales

El proyecto está organizado **por tipo de componente** en un único módulo `:app`. No existe todavía una capa `domain` ni una separación formal `data` ↔ `ui` mediante repositorios.

| Paquete | Responsabilidad actual |
|---|---|
| `data` | Modelos (`PartidoPorra`, `JornadaPorra`, `Participante`), datos de prueba en memoria (`object PorraDePrueba`) y lectura del JSON de *assets* (`leerParticipantes`). |
| `navigation` | Estado de sesión (`SesionViewModel`), raíz de la app (`PorraApp`), contenedor con barras (`PantallaPrincipal`) y definición de pestañas (`Pestanas`). |
| `screens` | Cada archivo contiene **su ViewModel**, un *composable* «Ruta» con estado (p. ej. `JornadaRuta`) y un *composable* sin estado que recibe datos y *callbacks* (p. ej. `Jornada`). |
| `ui/theme` y `ui/theme/components` | Tema Material 3, tipografías, colores y componentes visuales reutilizables. |

### Gestión de estado

- **ViewModels** (`androidx.lifecycle.ViewModel`) obtenidos con `viewModel()` desde Compose: `SesionViewModel`, `JornadaViewModel`, `ResultadosViewModel` y `ClasificacionViewModel`.
- El estado se expone con **estado observable de Compose** (`mutableStateOf`, `mutableIntStateOf`, `mutableStateListOf`, `mutableStateMapOf`) con `private set`, no con `StateFlow` ni con una clase `UiState` única por pantalla.
- Patrón **state hoisting**: los *composables* sin estado reciben valores y lambdas (`onEditarGoles`, `onBorrar`, `onFiltroChange`…), y las acciones se delegan a funciones del ViewModel (`vm::editarGoles`).
- La pantalla de bienvenida usa `rememberSaveable` para conservar el texto de los campos ante cambios de configuración.

### Inyección de dependencias

No hay inyección de dependencias (ni manual ni con librería). Los ViewModels acceden directamente al `object PorraDePrueba`, y la clasificación se carga desde la UI llamando a `leerParticipantes(LocalContext.current)` dentro de un `LaunchedEffect`.

### Flujo de datos

```text
PorraDePrueba (object en memoria) ──► JornadaViewModel / ResultadosViewModel ──► Jornada / Resultados
assets/participantes.json ──► leerParticipantes(Context) ──► ClasificacionViewModel.cargar() ──► Clasificacion
                                       (invocado desde ClasificacionRuta con LaunchedEffect)
Eventos de UI ──► callbacks ──► funciones del ViewModel ──► estado Compose ──► recomposición
```

No hay persistencia local ni acceso a red: todos los cambios (pronósticos, borrados, alias editado) viven en memoria y se pierden al cerrar la app. Tampoco hay estrategia *offline-first*.

---

## 4. Funcionalidades y cobertura de la rúbrica

Leyenda: ✅ implementado · 🟡 parcial · ❌ pendiente

| Bloque | Estado | Resumen |
|---|---|---|
| Modelo de datos | 🟡 | `data class` inmutables, pero dependientes de recursos Android y textos fuera de `strings.xml`. |
| Formularios y validación | 🟡 | Formulario de bienvenida y diálogo de alias; validación mínima. |
| Listas | 🟡 | `LazyColumn` con claves y componentes reutilizables; sin `@Preview`. |
| Navegación | 🟡 | Barra inferior funcional sin librería de navegación; sin detalle con argumentos ni pila. |
| Arquitectura MVVM | 🟡 | ViewModels por pantalla; sin `Repository` ni inyección. |
| Persistencia local (Room / DataStore) | ❌ | No implementada. |
| Red, serialización y modo sin conexión | ❌ | No implementada. |
| Ampliación en la nube | ❌ | No implementada (opcional). |
| Tests unitarios | ❌ | Solo los tests de plantilla. |

### Modelo de datos 🟡

- ✅ `PartidoPorra`, `JornadaPorra` y `Participante` son `data class` con todas sus propiedades `val` y listas de solo lectura (`List`).
- 🟡 El modelo **no está totalmente separado de Android**: `PartidoPorra` guarda el escudo como `Int` de `R.drawable`, y `Pestanas` (en `navigation`) depende de `ImageVector` de Compose.
- ❌ Los textos de la interfaz están *hardcodeados* en los *composables*; `strings.xml` solo contiene `app_name`.

### Formularios y validación 🟡

- ✅ `PantallaBienvenida`: dos `OutlinedTextField` (alias y código de grupo) con `rememberSaveable`, iconos y *placeholders*.
- ✅ Pantalla Perfil para editar alias y código de grupo, con mensaje de error (`isError` / `supportingText`) si el alias queda vacío y botón «Guardar cambios» deshabilitado mientras no haya cambios válidos.
- ✅ Diálogo de edición de alias en Clasificación (`AlertDialog` + `OutlinedTextField`).
- ✅ Buscador con botón de limpiar en Clasificación.
- 🟡 En la bienvenida la validación es mínima: un alias vacío se sustituye por «Sin Usuario» (`SesionViewModel.entrar`). El nuevo alias se ignora si está en blanco y se recorta con `trim()`, y los contadores de goles no bajan de 0.
- 🟡 El código de grupo es opcional y no se valida; solo se guarda y se edita en Perfil.

### Listas 🟡

- ✅ `LazyColumn` en Jornada, Resultados y Clasificación, con cabecera (`item {}`) y elementos (`items {}`).
- ✅ Claves estables: `key = { it.id }` en partidos; en Clasificación se usa `key = { it.nombre }` (funciona, pero depende de que los nombres sean únicos).
- ✅ Filtrado de la clasificación con `FilterChip` (*Todos / Top 3*) y búsqueda por texto; borrado de elementos.
- ✅ Componentes reutilizables: `Partido`, `PorraFilterChip`, `PorraTopAppBar`, `PorraNavigationBar`, `Background`, y filas privadas `FilaParticipante`, `InsigniaPosicion`, `FilaPartidoResultado`.
- ❌ No hay ninguna función `@Preview` en el proyecto.

### Navegación 🟡

- ✅ Barra inferior Material 3 (`NavigationBar`) con cuatro pestañas definidas en el `enum Pestanas`.
- ✅ La pestaña activa se guarda en `SesionViewModel`, por lo que sobrevive a cambios de configuración.
- 🟡 La navegación se resuelve con un `when (pestana)` en `PantallaPrincipal` y un `if (alias == null)` en `PorraApp`; no se usa Navigation Compose ni Navigation 3.
- ❌ No existe pantalla de detalle con argumentos ni gestión de la pila: el botón «Atrás» cierra la aplicación desde cualquier pestaña.

### Arquitectura MVVM 🟡

- ✅ Un ViewModel por pantalla con estado de solo lectura hacia fuera (`private set`) y funciones de evento.
- ✅ Separación entre *composables* con estado («Ruta») y sin estado.
- 🟡 Estado con `mutableStateOf` en lugar de `StateFlow` + `UiState`; los ViewModels están definidos en los mismos archivos que la UI.
- ❌ No hay interfaz `Repository`, ni capa `domain`, ni inyección manual de dependencias (p. ej. `AppContainer` o `ViewModelProvider.Factory`). La lectura del JSON necesita un `Context` y se lanza desde la UI.
- Nota: los puntos de la barra superior (`puntos = 38`) y del usuario en la clasificación son valores fijos.

### Persistencia local ❌

No hay Room ni DataStore. El botón «Guardar pronósticos» solo marca `guardado = true` en memoria.

### Red, serialización y modo sin conexión ❌

No hay Retrofit, `kotlinx-serialization` ni permiso `INTERNET` en el `AndroidManifest.xml`. El único dato «externo» es `assets/participantes.json`, leído con `org.json.JSONArray`.

### Ampliación en la nube ❌

No hay integración con Firebase ni Supabase.

### Tests unitarios ❌

Solo existen las plantillas generadas por Android Studio: `ExampleUnitTest` (`2 + 2 == 4`) y `ExampleInstrumentedTest`. Los ViewModels actuales no dependen de Android (salvo la carga del JSON), por lo que son buenos candidatos para los primeros tests.

---

## 5. Plan de hitos y versiones Git

El repositorio **no tiene todavía ninguna etiqueta Git**. La tabla relaciona cada hito con los commits existentes y marca el punto actual.

| Hito | Contenido esperado | Estado | Commits relacionados |
|---|---|---|---|
| `v0.1-tema2` | Pantallas en Compose, Material 3, formulario, estado y *hoisting* | ✅ Alcanzado (sin etiqueta) | `e7513bc` … `8801976` (bienvenida, jornada, resultados, clasificación, barras, perfil) |
| `v0.2-listas` | `LazyColumn`, claves, componentes reutilizables, `@Preview` | 🟡 **Punto actual** — faltan `@Preview` | `6dce934` Añadir LazyColumn, filtros y edición/borrado |
| `v0.3-navegacion` | Barra inferior, detalle con argumentos, pila de navegación | 🟡 Parcial — solo barra inferior | `87c4a18`, `9876e3b`, `8801976` |
| `v0.4-arquitectura` | MVVM, `StateFlow`/`UiState`, `Repository` como interfaz, inyección manual | 🟡 Parcial — ViewModels sin repositorio | `ac904c7` Arquitectura MVVM con ViewModel… |
| `v0.5-room` | Room + KSP y DataStore Preferences | ❌ Pendiente | — |
| `v0.6-red` | Retrofit + `kotlinx-serialization`, Room como fuente única de verdad | ❌ Pendiente | — |
| `v0.7-nube` *(opcional)* | Firebase o Supabase | ❌ Pendiente | — |

**Situación actual:** rama `master`, último commit `6dce934`. El proyecto cubre el Tema 2 y la mayor parte del bloque de listas, con avances parciales en navegación y arquitectura.

---

## 6. Configuración y ejecución

### Requisitos previos

- **Android Studio** en una versión compatible con **AGP 9.4.1** y **Gradle 9.6.0**.
- **JDK**: el daemon de Gradle usa **JDK 25** (`gradle/gradle-daemon-jvm.properties`); si no está instalado, Gradle lo descarga automáticamente mediante el plugin *foojay-resolver*. El código se compila con compatibilidad Java 11.
- **Android SDK Platform 37** instalado.
- Emulador o dispositivo con **Android 7.0 (API 24)** o superior.

### Clonar

```bash
git clone <url-del-repositorio>
cd PorraDamNueva
```

### Configurar

No hace falta configuración adicional: el proyecto **no usa claves, URLs remotas ni credenciales**. `local.properties` (ignorado por Git) solo contiene la ruta del SDK (`sdk.dir`), que Android Studio genera al abrir el proyecto.

Los datos de prueba están en `app/src/main/java/com/example/porradam/data/PorraDePrueba.kt` y `app/src/main/assets/participantes.json`.

### Compilar y ejecutar

Desde Android Studio: abrir la carpeta del proyecto, esperar a la sincronización de Gradle y ejecutar la configuración **app**.

Desde la terminal (Windows):

```powershell
.\gradlew.bat assembleDebug
```

```powershell
.\gradlew.bat installDebug
```

En Linux/macOS, usar `./gradlew` en lugar de `.\gradlew.bat`.

### Lanzar los tests

Tests unitarios locales (`app/src/test`):

```powershell
.\gradlew.bat test
```

Tests instrumentados (`app/src/androidTest`, requieren emulador o dispositivo conectado):

```powershell
.\gradlew.bat connectedAndroidTest
```
