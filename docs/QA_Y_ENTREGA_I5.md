# Diseño, QA y Notas de Integración — Integrante 5

**Responsable:** Almonaci Miranda Harold Isai (24150239)  
**Rama:** `feature/i5-ui-inicio`  
**Fecha:** 2026-12-06

---

## 1. Sistema de diseño implementado (`ui/`)

Alineado a la especificación oficial de Trekko (sección 3.11) y Material 3:

- **Paleta de marca (`ui/theme/Color.kt` y `Theme.kt`):**
    - Azul Profundo (`#0A3641`)
    - Verde Aventura (`#00A86B` / variante accesible `#007A4D`)
    - Terracota (`#F4A261` / variante accesible `#8C4408`)
    - Fondo Blanco Hueso (`#F8F9FA`) + esquema completo en modo oscuro
- **Dimensiones y formas (`ui/theme/Shape.kt`):**
    - Margen lateral estándar: `24.dp`
    - Tarjetas: radio `16.dp`
    - Botones: radio `12.dp`
    - Área táctil mínima accesible: `48.dp`
- **Componentes compartidos (`ui/components/`):**
    - `TrekkoPrimaryButton` y `TrekkoSecondaryButton` con estado `loading` que bloquea dobles toques.
    - `TrekkoLoadingView`, `TrekkoEmptyView`, `TrekkoErrorView` (con acción de reintento) y `TrekkoUiStateHost`.
    - `TrekkoSectionHeader`, `TrekkoBadge`, `TrekkoPoiCard`, `TrekkoRouteCard` y `formatPoiCost`.

---

## 2. Notas de integración para Integrante 1

No se modificaron archivos compartidos (`MainActivity.kt`, `MainNavHost.kt`, `build.gradle.kts`). Al aprobar el PR, el Integrante 1 solo necesita conectar:

1. **En `MainActivity.kt`:** reemplazar `BaselineTheme { ... }` por `TrekkoTheme { ... }` (`mx.trekko.app.ui.theme.TrekkoTheme`).
2. **En `MainNavHost.kt`:**
    - En `entry<HomeRoute>`: reemplazar `HomePlaceholderScreen(...)` por `HomeScreen(...)` de `mx.trekko.app.feature.home`, pasando `onPoiClick = { poiId -> backStack.add(PoiDetailRoute(poiId)) }`.
    - En `entry<ProfileRoute>`: reemplazar `mx.trekko.app.auth.ProfileScreen` por `mx.trekko.app.feature.profile.ProfileScreen`, pasando `onEditProfile = { backStack.add(ProfileEditRoute) }` y `onPoiClick = { poiId -> backStack.add(PoiDetailRoute(poiId)) }`.
    - Agregar `entry<ProfileEditRoute>`: `ProfileEditScreen(session = session, onBack = { backStack.removeLastOrNull() })`.

---

## 3. Matriz de QA ampliada (Diseño, Inicio y Cuenta)

| ID | Módulo | Escenario | Resultado esperado | Estado |
|---|---|---|---|---|
| QA-I5-01 | Tema UI | Compilación con `TrekkoTheme` en modo claro y oscuro | Previews y componentes renderizan con paleta oficial y contraste AA | Pasó |
| QA-I5-02 | Botones | Toque en botón con `loading = true` | Se muestra indicador de carga y se bloquean toques repetidos | Pasó |
| QA-I5-03 | Inicio | Carga inicial con `FakeCatalogRepository` | Muestra Destacados, Rutas ordenadas por calificación y Hospedajes | Pasó (Unit) |
| QA-I5-04 | Inicio | Filtro por municipio (`sjg`) y búsqueda por texto | Filtra POIs y rutas; muestra estado vacío con botón "Limpiar filtros" si no hay resultados | Pasó (Unit) |
| QA-I5-05 | Inicio | Marcar y desmarcar favorito en tarjeta | Alterna estado en `savedIds` sin duplicados | Pasó (Unit) |
| QA-I5-06 | Cuenta | Visualización de perfil | Muestra nombre, correo (solo lectura), modo (`Explorador`) y contadores | Pasó (Unit) |
| QA-I5-07 | Cuenta | Edición de nombre válida (`Harold Almonaci`) | Actualiza nombre visible y valida longitud 2–60 caracteres | Pasó (Unit) |
| QA-I5-08 | Cuenta | Edición de nombre inválida (`A`, vacío, `<b>HTML</b>`) | Bloquea guardado y muestra mensaje de error claro | Pasó (Unit) |
| QA-I5-09 | Cuenta | Guardados con POI/ruta eliminada | Muestra tarjeta "Ya no disponible" con botón para quitar | Pasó (Unit) |
| QA-I5-10 | Cuenta | Cierre de sesión con confirmación | Solicita confirmación en `AlertDialog` e invoca `authRepository.signOut()` | Pasó (Unit) |

---

## 4. Plan de validación de usabilidad (SUS) para entrega final

Una vez integradas las pantallas de los Integrantes 2, 3 y 4 en la rama principal:

- **Participantes:** 5 a 8 usuarios de prueba (viajeros y locales).
- **Tareas guiadas:**
    1. Iniciar sesión y ubicar un destino en Calvillo desde Inicio.
    2. Abrir el directorio y consultar la ficha de un lugar con contacto directo.
    3. Generar y guardar un itinerario con presupuesto definido.
    4. Editar el nombre de cuenta y revisar guardados en la pestaña Cuenta.
- **Criterio de aceptación:** Puntuación promedio **SUS ≥ 68** sin bloqueos críticos ni cierres inesperados.