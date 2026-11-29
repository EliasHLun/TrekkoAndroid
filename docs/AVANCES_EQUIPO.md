# Avances del equipo
Cada integrante agrega una entrada al terminar una tarea.

## Cómo registrar un avance

Copia esta plantilla al final de la sección de tu integrante:

```markdown
### AAAA-MM-DD — Título breve
- **Rama:** `feature/iX-tarea`
- **Qué se hizo:** ...
- **Archivos principales:** ...
- **Pendientes:** ...
```

Reglas:

- Una entrada por tarea terminada, no por cada commit.
- Si algo queda a medias, dilo explícitamente.

## Equipo

| Integrante | Nombre | No. Ctrl. | Rol |
| :---: | :--- | :---: | :--- |
| 1 | Suarez Licea Jesus | 24150047 | Líder Android: proyecto base, sesión, navegación e integración |
| 2 | Jiménez Saldivar Edgar Miguel | 23151211 | Catálogo: directorio, filtros, ficha de lugar, contacto, mapa |
| 3 | Luna Hernández Jonathan Elías | 21151088 | Itinerarios y modo sin conexión (Room) |
| 4 | Garcia Castorena Jose Guadalupe | 24150042 | Firebase: configuración, datos de prueba y reglas |
| 5 | Almonaci Miranda Harold Isai | 24150239 | Diseño, Inicio, Cuenta, pruebas y entrega |


## Resumen del sprint

| Integrante | Rol | Estado | Última actualización |
|---|---|---|---|
| 1 | Base, sesión, navegación e integración | **Listo** | 2026-11-28 |
| 2 | Catálogo, filtros, ficha y mapa | Sin avances registrados | — |
| 3 | Itinerarios y modo sin conexión | Sin avances registrados | — |
| 4 | Firebase, reglas y seed | Sin avances registrados | — |
| 5 | Diseño, Inicio, Cuenta, pruebas y docs | Sin avances registrados | — |

---

## Integrante 1 — Base local

### 2026-11-28 — Entrega completa de la base local

- **Rama:** `feature/i1-base-local`
- **Estado:** Listo; commits y tag los gestiona el usuario.

#### Entregado

1. **Proyecto base y Gradle**
   - Paquete `mx.trekko.app`, `minSdk 24`, `compileSdk/targetSdk 37`.
   - AGP 9.4.1, Gradle 9.6, Kotlin 2.2.10 y Compose BOM 2026.02.01.
   - Flags de `BuildConfig`: `USE_FAKE_DATA=true`, `MAP_ENABLED=false`, `HOST_PANEL_ENABLED=false`.
   - Dependencias de Hilt, Navigation 3, DataStore, Firebase BOM, coroutines, serialización y Coil.
   - `google-services` declarado con `apply false`; no existe `google-services.json`.

2. **Application, tema y utilidades**
   - `TrekkoApplication` con `@HiltAndroidApp`.
   - `BaselineTheme` en `common/theme/`.
   - `UiState`, `AppError`, `Validators` y `Formatters`.

3. **Modelos y contratos**
   - `UserProfile`, `Category`, `Municipality`, `Poi`, `ItineraryStop` e `Itinerary`.
   - `AuthSession`, `CatalogFilters` e `ItineraryRequest`.
   - Interfaces `AuthRepository`, `UserRepository`, `CatalogRepository` e `ItineraryRepository`.

4. **Datos demo y fakes**
   - 5 municipios, 5 categorías y 16 POIs, incluido un hospedaje con `categoriaId = "hospedaje"`.
   - `FakeCatalogRepository`, `FakeItineraryRepository` y `FakeUserRepository`.

5. **Autenticación local**
   - DataStore con sesión persistente y contraseña en hash SHA-256.
   - Cuenta demo `demo@trekko.mx` / `trekko123`.
   - Login, registro, correo duplicado, logout y restauración de sesión.
   - 5 pruebas unitarias de autenticación.

6. **Hilt y Firebase inactivo**
   - `AppModule`, `FirebaseModule` y `RepositoryModule`.
   - Selección por `USE_FAKE_DATA` para Auth y User con `Provider`.
   - `FirebaseAuthRepository`, `FirebaseUserRepository` y mapeo `toAppError` listos, sin uso en modo local.

7. **Navegación 3 y gate de sesión**
   - Claves tipadas `NavKey` con `@Serializable` en `navigation/Routes.kt`.
   - `AuthNavHost` y `MainNavHost` con `rememberNavBackStack`, `NavDisplay`, `entryProvider` y decoradores de estado/ViewModel.
   - Splash, gate de sesión y barra inferior con cuatro pestañas.
   - Una pila de navegación independiente por pestaña.

8. **Pantallas reales de la entrega**
   - Login y registro con validaciones, errores, loading y mostrar/ocultar contraseña.
   - Cuenta real (`ProfileRoute`) con nombre, correo y cierre de sesión con confirmación.

9. **QA y APK**
   - Build limpio y pruebas unitarias en verde.
   - 16/16 casos de la matriz ejecutados en emulador API 37.
   - Sin crashes, ANR ni datos sensibles en logcat.
   - APK: `app/build/outputs/apk/debug/app-debug.apk`.

10. **Documentación**
    - README, contratos, rutas, estado, pendientes, bitácora y workflow de CI integrados en `docs/` y `.github/`.


#### Notas


- N/A


#### Pendiente

- Revisión del usuario, commit final y tag local.
- Conectar Firebase y reemplazar los repositorios fake de catálogo e itinerarios.

---

## Integrante 2 — Catálogo y mapa

Sin avances registrados.

**Siguiente foco:** directorio real, filtros por municipio/categoría/costo/texto, ficha de POI, contacto y mapa.

## Integrante 3 — Itinerarios y offline

Sin avances registrados.

**Siguiente foco:** generador real, guardado de itinerarios, Room para consulta sin conexión y pruebas.

## Integrante 4 — Firebase y datos

Sin avances registrados.

**Siguiente foco:** `google-services.json`, reglas, índices, seed y colecciones descritas en el README.

## Integrante 5 — Diseño, Inicio, Cuenta y QA

Sin avances registrados.

**Siguiente foco:** tema final, pantallas de Inicio y Cuenta editables, componentes compartidos y matriz de QA ampliada.

---

## Bitácora cronológica

| Fecha | Integrante | Avance |
|---|---|---|
| 2026-11-28 | 1 | Base local completa: Gradle, auth, Nav3 |

## Bloqueos abiertos

| Fecha | Integrante | Bloqueo | Qué se necesita |
|---|---|---|---|
| — | 4 | Firebase aún no conectado | Proyecto Firebase, `google-services.json` y reglas |

