# Trekko

Aplicación Android nativa de turismo para Aguascalientes y sus Pueblos Mágicos. El MVP permite **descubrir lugares, contactar prestadores, guardar rutas y consultar itinerarios sin internet**.

**Stack:** Kotlin · Jetpack Compose · Firebase Auth · Navigation 3.

**Recorrido principal:** registro/login → Inicio → directorio de lugares con filtros → ficha del lugar (llamada y WhatsApp) → generador de itinerario con costo y duración → guardar → consultar sin internet.

---

## Índice

1. [Requisitos](#1-requisitos)
2. [Cómo correr en local](#2-cómo-correr-en-local)
3. [Navegación](#3-navegación)
4. [Estructura del repositorio](#4-estructura-del-repositorio)
5. [Colecciones de Firestore](#5-colecciones-de-firestore)
6. [Flujo de trabajo y equipo](#6-flujo-de-trabajo-y-equipo)

---

## 1. Requisitos

- Android Studio estable reciente con SDK de Android.
- JDK incluido con Android Studio.
- Emulador o teléfono con depuración USB.
- Git.

## 2. Cómo correr en local

La entrega actual funciona sin Firebase: **no necesitas `google-services.json`**.

1. Abre la carpeta del proyecto en Android Studio y espera a que termine la sincronización de Gradle.
2. Selecciona un emulador o teléfono y presiona **Run ▶**.

Por terminal:

```powershell
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:testDebugUnitTest
```

APK: `app\build\outputs\apk\debug\app-debug.apk`.

### Flags

| Flag | Valor local | Significado |
|---|---|---|
| `USE_FAKE_DATA` | `true` | Auth local y repositorios fake |
| `MAP_ENABLED` | `false` | Mapa apagado |
| `HOST_PANEL_ENABLED` | `false` | Panel de anfitrión apagado |

### Cuenta demo local

| Campo | Valor |
|---|---|
| Correo | `demo@trekko.mx` |
| Contraseña | `trekko123` |

> Cuando se conecte Firebase: coloca `google-services.json` en `app/`, aplica el plugin `google-services` y cambia `USE_FAKE_DATA` a `false`.

## 3. Navegación

La app usa **Jetpack Navigation 3**. Las rutas son claves `NavKey` con `@Serializable` en `navigation/Routes.kt`; no se navega con strings.

| Pestaña | Clave |
|---|---|
| Inicio | `HomeRoute` |
| Directorio | `CatalogRoute` |
| Itinerarios | `ItinerariesRoute` |
| Cuenta | `ProfileRoute` |

Cada pestaña conserva su propia pila de navegación. `Cuenta` usa la clave `ProfileRoute` para no romper el contrato existente.

## 4. Estructura del repositorio

```text
Trekko/
├── app/src/main/java/mx/trekko/app/
│   ├── MainActivity.kt            (Integrante 1)
│   ├── navigation/                (Integrante 1)
│   ├── auth/                      (Integrante 1)
│   ├── di/                        (Integrante 1)
│   ├── common/                    (tema y utilidades: Integrante 1)
│   ├── data/
│   │   ├── model/                 (contrato de datos: Integrantes 4 y 1)
│   │   ├── repository/            (interfaces: Integrante 1)
│   │   ├── fake/                  (datos demo: Integrante 1)
│   │   ├── remote/                (Firestore)
│   │   └── local/                 (Room y DataStore: Integrante 3)
│   ├── ui/                        (tema y componentes: Integrante 5)
│   └── feature/
│       ├── home/                  (Integrante 5)
│       ├── profile/               (Integrante 5)
│       ├── catalog/               (Integrante 2)
│       ├── map/                   (Integrante 2)
│       └── itineraries/           (Integrante 3)
├── firebase/                      (reglas e índices: Integrante 4)
├── scripts/seed/                  (datos de prueba: Integrante 4)
├── docs/                          (documentación)
└── README.md
```

**Archivos compartidos** (`build.gradle.kts`, `libs.versions.toml`, `AndroidManifest.xml`, rutas de navegación): solo los modifica el Integrante 1. Si necesitas una dependencia o un permiso nuevo, pídelo explicando qué librería y para qué.

## 5. Colecciones de Firestore

### Principios del modelo

1. Firestore es documental: las relaciones se representan con IDs.
2. Room es la fuente local de verdad; la UI lee Room y Firestore actualiza Room.
3. Las paradas guardan un snapshot del POI para mostrarse sin consultar `pois`.
4. Los hospedajes no tienen colección propia: son POIs con `categoriaId = "hospedaje"`.
5. La calificación es un campo plano; no hay módulo de reseñas en el MVP.
6. Los favoritos son IDs en `users.savedIds[]`; no se duplican documentos.
7. Los IDs son estables para permitir seed idempotente y enlaces profundos.
8. Los arrays tienen límite: 40 paradas, 10 fotos, 10 intereses y 200 favoritos.

`id` y `uid` en los modelos son el ID del documento de Firestore; no se guardan como campos dentro del documento.

### Fechas en Firestore y Kotlin

Los campos de fecha se declaran como `timestamp` en Firestore, pero en `data/model/` se representan como `Long` (epoch en milisegundos):

| Campo Firestore | Tipo Firestore | Tipo Kotlin |
|---|---|---|
| `fechaCreacion` | timestamp | `Long` |
| `fechaActualizacion` | timestamp | `Long` |
| `fecha` | timestamp | `Long` |
| `creadoEn` | timestamp | `Long` |
| `actualizadoEn` | timestamp | `Long` |

El repositorio remoto debe convertir `Timestamp` → `Long` antes de llamar a `toObject()` y `Long` → `Timestamp` al escribir, o usar `serverTimestamp()` para los campos de creación y actualización.

### `users/{uid}`

Documento privado del usuario. El ID es el UID de Firebase Auth.

| Campo | Tipo | Oblig. | Ejemplo | Validación |
|---|---|---|---|---|
| `nombre` | string | Sí | `Javier Delgado` | 2–80 caracteres, sin HTML |
| `correo` | string | Sí | `javier@trekko.mx` | Correo válido, minúsculas, inmutable |
| `modo` | string | Sí | `explorador` | `explorador`, `creador`, `anfitrion`; MVP solo explorador |
| `savedIds` | array&lt;string&gt; | No | `["poi-presa-calles", "route-sjg-2-dias"]` | Máx. 200; sin duplicados; prefijo `poi-` o `route-` |
| `fechaCreacion` | timestamp | Sí | `2026-11-20T10:00:00Z` | `serverTimestamp()`; en Kotlin `Long` |
| `fechaActualizacion` | timestamp | Sí | `2026-11-28T18:00:00Z` | `serverTimestamp()`; en Kotlin `Long` |

- `correo` y `modo` no se editan desde la app.
- `savedIds` se actualiza con `arrayUnion` y `arrayRemove`.
- El contador de guardados se calcula con `savedIds.size()`, no se almacena.

### `categories/{id}`

Catálogo administrado. Solo lectura para la app.

| Campo | Tipo | Oblig. | Ejemplo | Validación |
|---|---|---|---|---|
| `nombre` | string | Sí | `Naturaleza` | Único, 3–40 caracteres |
| `icono` | string | Sí | `forest` | Clave de icono Material |
| `orden` | int | Sí | `1` | 1–99; orden de chips |
| `activo` | boolean | Sí | `true` | Solo activas se muestran |

Categorías del MVP:

| ID | Nombre | Icono | Orden |
|---|---|---|---|
| `naturaleza` | Naturaleza | `forest` | 1 |
| `aventura` | Aventura | `hiking` | 2 |
| `cultura` | Cultura | `museum` | 3 |
| `gastronomia` | Gastronomía | `restaurant` | 4 |
| `hospedaje` | Hospedaje | `hotel` | 5 |

### `municipalities/{id}`

| Campo | Tipo | Oblig. | Ejemplo | Validación |
|---|---|---|---|---|
| `nombre` | string | Sí | `San José de Gracia` | 3–60 caracteres |
| `estado` | string | Sí | `Aguascalientes` | Texto |
| `latitud` | double | Sí | `22.1500` | −90 a 90 |
| `longitud` | double | Sí | `-102.4167` | −180 a 180 |
| `activo` | boolean | Sí | `true` | Solo activos |
| `orden` | int | Sí | `4` | 1–99 |

Municipios del MVP: `ags` (Aguascalientes), `cal` (Calvillo), `asientos` (Real de Asientos), `sjg` (San José de Gracia), `pab` (Pabellón de Hidalgo).

### `pois/{id}`

Colección única para naturaleza, aventura, cultura, gastronomía y **hospedaje**.

| Campo | Tipo | Oblig. | Ejemplo | Validación |
|---|---|---|---|---|
| `nombre` | string | Sí | `Presa Plutarco Elías Calles` | 2–120 caracteres |
| `categoriaId` | string | Sí | `naturaleza` | ID existente y activo |
| `municipioId` | string | Sí | `sjg` | ID existente y activo |
| `descripcion` | string | Sí | `Un paisaje de agua y horizonte abierto...` | 20–600 caracteres |
| `direccion` | string | Sí | `Presa Calles, San José de Gracia` | 5–200 caracteres |
| `latitud` | double | Sí | `22.1400` | −90 a 90 |
| `longitud` | double | Sí | `-102.4300` | −180 a 180 |
| `horario` | string | Sí | `Mar a dom 8:00–17:00` | 3–120 caracteres |
| `costo` | double | Sí | `40.0` | ≥ 0; MXN |
| `unidadCosto` | string | Sí | `promedio` | `promedio`, `/ persona`, `/ noche`, `/ grupo`, `Gratis` |
| `duracionEstimadaMin` | int | Sí | `120` | ≥ 0; hospedaje = 0 |
| `telefono` | string | No | `4491234567` | 10 dígitos o E.164 |
| `whatsapp` | string | No | `524491234567` | 10–15 dígitos con lada país |
| `fotos` | array&lt;string&gt; | No | `["https://.../presa.webp"]` | Máx. 10; URLs https |
| `calificacion` | double | Sí | `4.5` | 0–5; un decimal; 0 = sin calificación |
| `autorNombre` | string | No | `Javier Delgado` | 0–80 caracteres; vacío si no aplica |
| `autorHandle` | string | No | `@soyJavierDelgado` | `^@[A-Za-z0-9._]{3,30}$` o vacío |
| `publicado` | boolean | Sí | `true` | Solo publicados visibles |
| `destacado` | boolean | No | `true` | Alimenta Inicio |
| `creadoEn` | timestamp | Sí | `2026-11-20T10:00:00Z` | `serverTimestamp()`; en Kotlin `Long` |
| `actualizadoEn` | timestamp | Sí | `2026-11-28T18:00:00Z` | `serverTimestamp()`; en Kotlin `Long` |

- Hospedaje: `categoriaId = "hospedaje"`, `unidadCosto = "/ noche"` y `duracionEstimadaMin = 0`.
- `costo = 0` exige `unidadCosto = "Gratis"`.

### `routes/{id}`

Plantilla pública de recorrido. ID estable `route-<slug>`.

| Campo | Tipo | Oblig. | Ejemplo | Validación |
|---|---|---|---|---|
| `titulo` | string | Sí | `San José de Gracia en 2 días` | 2–120 caracteres |
| `descripcion` | string | Sí | `Dos días entre el pueblo, la presa y los cañones...` | 20–800 caracteres |
| `categoriaId` | string | Sí | `naturaleza` | ID existente |
| `municipioId` | string | Sí | `sjg` | ID existente |
| `dias` | int | Sí | `2` | 1–15 |
| `duracionMin` | int | Sí | `900` | ≥ 1; incluye traslados y esperas |
| `duracionMaxMin` | int | No | `1200` | ≥ `duracionMin`; rango estimado |
| `costoTotal` | double | Sí | `320.0` | ≥ 0; paradas + traslados estimados |
| `calificacion` | double | Sí | `4.6` | 0–5 |
| `autorNombre` | string | Sí | `Javier Delgado` | 2–80 caracteres |
| `autorHandle` | string | Sí | `@soyJavierDelgado` | `^@[A-Za-z0-9._]{3,30}$` |
| `portadaUrl` | string | Sí | `https://.../sjg-2-dias.webp` | URL https |
| `paradas` | array&lt;map&gt; | Sí | Ver estructura de `paradas[]` | 2–40; al menos una por día |
| `tipo` | string | Sí | `trekko_original` | `trekko_original`, `comunitaria` |
| `publicado` | boolean | Sí | `true` | Solo publicadas |
| `creadoEn` | timestamp | Sí | `2026-11-20T10:00:00Z` | `serverTimestamp()`; en Kotlin `Long` |
| `actualizadoEn` | timestamp | Sí | `2026-11-28T18:00:00Z` | `serverTimestamp()`; en Kotlin `Long` |

### `itineraries/{id}`

Copia privada del usuario.

IDs recomendados:

```text
iti_<uid>_<routeId>_<yyyyMMdd>
iti_<uid>_<epochMillis>
```

| Campo | Tipo | Oblig. | Ejemplo | Validación |
|---|---|---|---|---|
| `userId` | string | Sí | `uid_demo_001` | Igual a `request.auth.uid` |
| `routeId` | string/null | No | `route-sjg-2-dias` | `null` si es generado |
| `titulo` | string | Sí | `San José de Gracia en 2 días` | 2–120 caracteres |
| `descripcion` | string | No | `Dos días entre el pueblo...` | ≤ 800 caracteres |
| `municipioId` | string | Sí | `sjg` | ID existente |
| `fecha` | timestamp | Sí | `2026-12-05T09:00:00Z` | Fecha de inicio; en Kotlin `Long` |
| `dias` | int | Sí | `2` | 1–15 |
| `presupuesto` | double | Sí | `1200.0` | ≥ 0 |
| `intereses` | array&lt;string&gt; | No | `["naturaleza", "cultura"]` | Máx. 10; IDs de categoría |
| `paradas` | array&lt;map&gt; | Sí | Ver estructura de `paradas[]` | 1–40; snapshot |
| `costoTotal` | double | Sí | `320.0` | ≥ 0 |
| `duracionTotalMin` | int | Sí | `900` | ≥ 0 |
| `origen` | string | Sí | `ruta` | `ruta`, `generado` |
| `offlinePackStatus` | string | Sí | `descargado` | `descargado`, `pendiente`, `no_descargado` |
| `creadoEn` | timestamp | Sí | `2026-11-28T18:00:00Z` | `serverTimestamp()`; en Kotlin `Long` |
| `actualizadoEn` | timestamp | Sí | `2026-11-28T18:00:00Z` | `serverTimestamp()`; en Kotlin `Long` |

### Estructura compartida de `paradas[]`

Se usa igual en `routes` y `itineraries`. En rutas es la plantilla; en itinerarios es el snapshot personal.

| Campo | Tipo | Oblig. | Ejemplo | Validación |
|---|---|---|---|---|
| `poiId` | string | Sí | `poi-centro-sjg` | ID existente; prefijo `poi-` |
| `dia` | int | Sí | `1` | 1–`dias` |
| `orden` | int | Sí | `1` | ≥ 1; único por día |
| `horaInicio` | string | Sí | `09:00` | Formato `HH:mm` entre 00:00 y 23:59 |
| `duracionMin` | int | Sí | `90` | > 0 |
| `costo` | double | Sí | `0.0` | ≥ 0 |
| `poiNombre` | string | Sí | `Centro de San José de Gracia` | 2–120 caracteres |
| `poiDescripcion` | string | No | `Desayuno local y plaza principal.` | ≤ 400 caracteres |
| `poiFoto` | string | No | `https://.../centro.webp` | URL https o vacío |
| `latitud` | double | Sí | `22.15` | −90 a 90 |
| `longitud` | double | Sí | `-102.4167` | −180 a 180 |
| `nota` | string | No | `Punto de encuentro` | ≤ 200 caracteres |

Reglas de integridad:

- `dias = max(paradas[].dia)`.
- Cada día debe tener al menos una parada.
- `orden` inicia en 1 y no se repite dentro del mismo día.
- Las horas deben ser coherentes dentro del mismo día.
- El snapshot debe permitir renderizar la parada sin consultar `pois`.

### Guardados (`savedIds[]`)

- Un favorito es un ID de POI (`poi-...`) o de ruta (`route-...`).
- Máximo 200 IDs, sin duplicados.
- Se actualiza con `arrayUnion` para guardar y `arrayRemove` para quitar.
- Las bajas locales se respetan aunque el remoto haga `arrayUnion`.
- El contador se calcula con `savedIds.size()`.
- En Room se normaliza en `saved_items` con `itemType = poi` o `route`.
- “Guardar itinerario” crea un documento en `itineraries`; no usa `savedIds`.
- Si un POI o ruta guardada ya no existe, la tarjeta muestra “Ya no disponible” y permite quitarla.

### Consultas del MVP

| Pantalla | Consulta |
|---|---|
| Inicio — destacados | `pois` where `publicado == true` and `destacado == true` order by `nombre` |
| Inicio — hospedajes | `pois` where `publicado == true` and `categoriaId == "hospedaje"` |
| Inicio — rutas | `routes` where `publicado == true` order by `calificacion desc` |
| Directorio | `pois` where `publicado == true` + filtros compatibles; texto en Room |
| Mis itinerarios | `itineraries` where `userId == auth.uid` order by `actualizadoEn desc` |

> Firestore no soporta `contains`; el filtro de texto se resuelve en Room. Los índices compuestos viven en `firebase/firestore.indexes.json`.

## 6. Flujo de trabajo y equipo

### Flujo de trabajo con Git

- **`main` siempre debe compilar.** Nadie hace push directo a `main`.
- Una rama por tarea: `feature/<integrante>-<tarea>`, por ejemplo `feature/i2-filtros-directorio`.

Rutina diaria:

```bash
git checkout main
git pull
git checkout -b feature/i2-filtros-directorio
```

Commits pequeños y frecuentes con mensajes claros:

- `feat(catalog): agrega filtro por municipio`
- `fix(auth): corrige cierre de sesión`
- `docs(spec): actualiza contrato de rutas`



### Equipo y responsabilidades

| Integrante | Nombre | No. Ctrl. | Rol | Carpetas propias | Suplente |
| :---: | :--- | :---: | :--- | :--- | :---: |
| 1 | Suarez Licea Jesus | 24150047 | Líder Android: proyecto base, sesión, navegación e integración | `navigation/`, `auth/`, `di/`, `MainActivity` | 5 |
| 2 | Jiménez Saldivar Edgar Miguel | 23151211 | Catálogo: directorio, filtros, ficha de lugar, contacto, mapa | `feature/catalog/`, `feature/map/` | 3 |
| 3 | Luna Hernández Jonathan Elías | 21151088 | Itinerarios y modo sin conexión (Room) | `feature/itineraries/`, `data/local/` | 2 |
| 4 | Garcia Castorena Jose Guadalupe | 24150042 | Firebase: configuración, reglas, índices y seed | `firebase/`, `scripts/seed/` | 1 |
| 5 | Almonaci Miranda Harold Isai | 24150239 | Diseño, Inicio, Cuenta, pruebas y entrega | `ui/`, `feature/home/`, `feature/profile/`, `docs/` | 1 |
