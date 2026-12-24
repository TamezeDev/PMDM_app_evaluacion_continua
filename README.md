# Colección de Videojuegos – PMDM (2.º DAM)

Aplicación Android desarrollada con **Kotlin**, **Jetpack Compose**, **Navigation 3** y **Room 3** para la actividad de evaluación continua del módulo de **Programación Multimedia y Dispositivos Móviles** (Prometeo).

## Descripción

App para gestionar una colección personal de videojuegos con persistencia local en SQLite. Permite visualizar el catálogo (`id`, título, categoría, horas jugadas y estado completado/por hacer), añadir y editar registros reutilizando el mismo formulario, eliminar con opción de deshacer y filtrar en tiempo real por título y categoría.

## Funcionalidades y ampliaciones

* **Gestión completa (CRUD):** añadir, editar reutilizando el formulario (`VideoJuegosForm`) y eliminar videojuegos mediante `LazyColumn` y `Card`, con `Scaffold`, `TopAppBar` y botón flotante (`+`).
* **Validación y estados de interfaz:** comprobación de campos obligatorios (título no vacío y horas válidas) con mensajes de error en el formulario, además de avisos cuando la lista está vacía o sin coincidencias de búsqueda.
* **Búsqueda y filtro en tiempo real:** campo de texto por título y menú desplegable por `Categoria` (`Accion`, `Aventura`, `RPG`, `Indie`, `Deportes`, `Estrategia`).
* **Deshacer al borrar:** `Snackbar` con acción **Deshacer** para recuperar el último videojuego eliminado en la base de datos.
* **Persistencia local con Room 3:** base de datos `videojuegos_db` con `BundledSQLiteDriver`, consultas reactivas mediante `Flow` (`collect` en `viewModelScope.launch`) y precarga de 15 videojuegos iniciales desde `DatosIniciales` cuando la tabla está vacía.
* **Navegación y arquitectura:** separación por capas con `AndroidViewModel` (`VideoGamesViewModel`), estado sellado (`VideoGamesListState`) y rutas tipadas con **Navigation 3** (`NavDisplay` y `NavKey` `@Serializable`).
* **Tema personalizado:** paleta propia para modo claro y oscuro (`PRDM_Tamayo_EzequielTheme`, con `dynamicColor = false`).

## Estructura del proyecto

```text
PRDM_Tamayo_Ezequiel/
├── build.gradle.kts
├── gradle/libs.versions.toml
└── app/src/main/java/com/zekiee/prdm_tamayo_ezequiel/
    ├── MainActivity.kt
    ├── domain/
    │   ├── entity/
    │   │   └── Videojuego.kt
    │   └── localData/
    │       ├── DatosIniciales.kt
    │       ├── dao/
    │       │   └── VideoJuegoDao.kt
    │       └── database/
    │           └── AppDatabase.kt
    └── ui/
        ├── components/
        │   ├── SearchVideoGameBox.kt
        │   ├── VideoGameItem.kt
        │   ├── VideoGamesList.kt
        │   └── VideoJuegoForm.kt
        ├── navigate/
        │   ├── Routes.kt
        │   └── AppNavigation.kt
        ├── screens/
        │   ├── VideoGamesMainScreen.kt
        │   └── VideoGameFormScreen.kt
        ├── state/
        │   └── VideoGamesListState.kt
        ├── theme/
        │   ├── Color.kt
        │   └── Theme.kt
        └── viewmodel/
            └── VideoGamesListViewModel.kt
```

## Tecnologías y requisitos

* **Lenguaje y build:** Kotlin `2.2.10`, AGP `9.9.3`, Java `11`.
* **SDK Android:** `minSdk = 28`, `targetSdk = 37`, `compileSdk = 37`.
* **Librerías principales:** Jetpack Compose (BOM `2026.02.01`, Material 3), `lifecycle-viewmodel-compose` (`2.11.1`), `navigation3-runtime` / `navigation3-ui` (`1.2.2`), `kotlinx-serialization-core` y Room 3 con `BundledSQLiteDriver`.

## Ejecución

1. Abrir el proyecto en **Android Studio** y esperar a la sincronización de Gradle.
2. Ejecutar en un emulador o dispositivo físico con Android 9.0 (API 28) o superior.

