# Trekko

Aplicación Android nativa de turismo para Aguascalientes y sus Pueblos Mágicos. El MVP permite **descubrir lugares, contactar prestadores, guardar rutas y consultar itinerarios sin internet**.

**Stack:** Kotlin · Jetpack Compose · Firebase Auth · Navigation 3.

---

## 1. Requisitos

- Android Studio estable reciente con SDK de Android.
- JDK incluido con Android Studio.
- Emulador o teléfono con depuración USB.
- Git.


## 2. Estructura del repositorio

```text
Trekko/
├── app/src/main/java/mx/trekko/app/
│   ├── MainActivity.kt
│   ├── navigation/                 (Integrante 1)
│   ├── auth/                       (Integrante 1)
│   ├── di/                         (Integrante 1)
│   ├── data/
│   │   ├── model/                  (contratos de datos)
│   │   ├── remote/                 (Firestore)
│   │   ├── local/                  (Room y DataStore: Integrante 3)
│   │   └── fake/                   (DemoData y fakes)
│   ├── ui/                         (tema y componentes: Integrante 5)
│   └── feature/
│       ├── home/                   (Integrante 5)
│       ├── catalog/                (Integrante 2)
│       ├── map/                    (Integrante 2)
│       ├── itineraries/            (Integrante 3)
│       └── account/                (Integrante 5)
├── firebase/                       (reglas e índices: Integrante 4)
├── scripts/seed/                   (datos de prueba: Integrante 4)
├── docs/                           (documentación)
└── README.md
```


---

## 3. Navegación definitiva

La barra inferior tiene exactamente cuatro pestañas:

| Pestaña | Responsabilidad |
|---|---|
| **Inicio**  | Destacados, rutas recomendadas y hospedajes |
| **Directorio** | Búsqueda, filtros y lista de POIs |
| **Itinerarios**  | Itinerarios guardados y consulta offline |
| **Cuenta** | Perfil, guardados, edición, privacidad y logout |

- Cada pestaña conserva su propia pila de navegación.


---

## 4. Colecciones de Firestore



### 4.1 `users/{uid}`

| Campo | Tipo | Obligatorio | Ejemplo | Notas |
|---|---|---|---|---|
| `nombre` | string | Sí | `Javier Delgado` | 2–80 caracteres |
| `correo` | string | Sí | `javier@trekko.mx` | Minúsculas; inmutable tras el alta |
| `modo` | string | Sí | `explorador` | `explorador`, `creador`, `anfitrion` |
| `savedIds` | array&lt;string&gt; | No | `["poi-presa-calles", "route-sjg-2-dias"]` | Favoritos de POIs y rutas; IDs con prefijo `poi-` o `route-`; máximo 200; sin duplicados |
| `fechaCreacion` | timestamp | Sí | `2026-11-20T10:00:00Z` | `serverTimestamp()` |
| `fechaActualizacion` | timestamp | Sí | `2026-11-28T18:00:00Z` | `serverTimestamp()` |



### 4.2 `categories/{id}`

| Campo | Tipo | Obligatorio | Ejemplo |
|---|---|---|---|
| `nombre` | string | Sí | `Naturaleza` |
| `icono` | string | Sí | `forest` |
| `orden` | int | Sí | `1` |
| `activo` | boolean | Sí | `true` |



### 4.3 `municipalities/{id}`

| Campo | Tipo | Obligatorio | Ejemplo |
|---|---|---|---|
| `nombre` | string | Sí | `San José de Gracia` |
| `estado` | string | Sí | `Aguascalientes` |
| `latitud` | double | Sí | `22.1500` |
| `longitud` | double | Sí | `-102.4167` |
| `activo` | boolean | Sí | `true` |
| `orden` | int | Sí | `4` |

### 4.4 `pois/{id}`

Los **hospedajes se guardan en esta misma colección** con `categoriaId = "hospedaje"`. No existe una colección separada de hoteles o cabañas.

| Campo | Tipo | Obligatorio | Ejemplo | Regla |
|---|---|---|---|---|
| `nombre` | string | Sí | `Presa Plutarco Elías Calles` | 2–120 caracteres |
| `categoriaId` | string | Sí | `naturaleza` | Debe existir en `categories` |
| `municipioId` | string | Sí | `sjg` | Debe existir en `municipalities` |
| `descripcion` | string | Sí | `Un paisaje de agua y horizonte...` | 20–600 caracteres |
| `direccion` | string | Sí | `Presa Calles, San José de Gracia` | Texto libre |
| `latitud` | double | Sí | `22.1400` | −90 a 90 |
| `longitud` | double | Sí | `-102.4300` | −180 a 180 |
| `horario` | string | Sí | `Mar a dom 8:00–17:00` | Texto legible |
| `costo` | double | Sí | `40.0` | ≥ 0; MXN |
| `unidadCosto` | string | Sí | `promedio` | `promedio`, `/ persona`, `/ noche`, `/ grupo`, `Gratis` |
| `duracionEstimadaMin` | int | Sí | `120` | ≥ 0; 0 en hospedaje |
| `telefono` | string | No | `4491234567` | 10 dígitos o E.164 |
| `whatsapp` | string | No | `524491234567` | Dígitos con lada país |
| `fotos` | array&lt;string&gt; | No | `["https://.../presa.webp"]` | Máximo 10; URLs de Storage |
| `calificacion` | double | Sí | `4.5` | 0–5; `0` = sin calificación |
| `autorNombre` | string | No | `Javier Delgado` | Vacío si no hay atribución |
| `autorHandle` | string | No | `@soyJavierDelgado` | `^@[a-zA-Z0-9._]{3,30}$` o vacío |
| `publicado` | boolean | Sí | `true` | Solo publicados se muestran |
| `destacado` | boolean | No | `true` | Alimenta Inicio |
| `creadoEn` | timestamp | Sí | `2026-11-20T10:00:00Z` | `serverTimestamp()` |
| `actualizadoEn` | timestamp | Sí | `2026-11-28T18:00:00Z` | `serverTimestamp()` |

**Formato de `costo` + `unidadCosto`:**

| `unidadCosto` | UI |
|---|---|
| `promedio` | `$150 promedio` |
| `/ persona` | `$80 / persona` |
| `/ noche` | `$1,500 / noche` |
| `/ grupo` | `$250 / grupo` |
| `Gratis` | `Gratis` |

### 4.5 `routes/{id}`

Una ruta es una **plantilla o compartida**. El detalle de ruta es la pantalla “San José de Gracia en 2 días”. No se confunde con `itineraries`, que es la copia personal guardada por el usuario.

| Campo | Tipo | Obligatorio | Ejemplo | Regla |
|---|---|---|---|---|
| `titulo` | string | Sí | `San José de Gracia en 2 días` | 2–120 caracteres |
| `descripcion` | string | Sí | `Dos días entre el pueblo, la presa...` | 20–800 caracteres |
| `categoriaId` | string | Sí | `naturaleza` | Debe existir |
| `municipioId` | string | Sí | `sjg` | Debe existir |
| `dias` | int | Sí | `2` | 1–15 |
| `duracionMin` | int | Sí | `900` | ≥ 1; minutos; incluye traslados y esperas |
| `duracionMaxMin` | int | No | `1200` | ≥ `duracionMin`; rango estimado |
| `costoTotal` | double | Sí | `320.0` | ≥ 0; paradas + traslados estimados |
| `calificacion` | double | Sí | `4.6` | 0–5 |
| `autorNombre` | string | Sí | `Javier Delgado` | Autor visible |
| `autorHandle` | string | Sí | `@soyJavierDelgado` | Handle visible |
| `portadaUrl` | string | Sí | `https://.../sjg-2-dias.webp` | Imagen principal |
| `paradas` | array&lt;map&gt; | Sí | Ver abajo | Mínimo 2; máximo 40 |
| `tipo` | string | Sí | `trekko_original` | `trekko_original` o `comunitaria` |
| `publicado` | boolean | Sí | `true` | Solo publicadas |
| `creadoEn` | timestamp | Sí | `2026-11-20T10:00:00Z` | `serverTimestamp()` |
| `actualizadoEn` | timestamp | Sí | `2026-11-28T18:00:00Z` | `serverTimestamp()` |

#### Estructura de `paradas[]` en `routes`

Cada parada incluye el **día y la hora** para que el detalle funcione sin cálculos adicionales y para que el snapshot sea autónomo sin internet.

```json
{
  "poiId": "poi-centro-sjg",
  "dia": 1,
  "orden": 1,
  "horaInicio": "09:00",
  "duracionMin": 90,
  "costo": 0.0,
  "poiNombre": "Centro de San José de Gracia",
  "poiDescripcion": "Desayuno local, plaza principal y tiempo para preparar el recorrido.",
  "poiFoto": "https://.../centro-sjg.webp",
  "latitud": 22.1500,
  "longitud": -102.4167,
  "nota": "Punto de encuentro"
}
```

Reglas de validación:

- `dia` entre `1` y `routes.dias`; debe existir al menos una parada por día.
- `orden` consecutivo y único dentro del mismo `dia`.
- `horaInicio` con formato `HH:mm` de 24 horas.
- `duracionMin > 0`; `costo ≥ 0`.
- `poiId` debe existir en `pois`, pero la parada conserva `poiNombre`, `poiDescripcion`, `poiFoto`, `latitud` y `longitud` como **snapshot** para modo offline.
- `duracionMin` y `duracionMaxMin` son estimaciones; no sustituyen un cálculo de ruta vial.

### 4.6 `itineraries/{id}`

Un itinerario es la **copia personal guardada** de una ruta o el resultado de una generación. Es lo que se descarga a Room para consulta sin internet.

| Campo | Tipo | Obligatorio | Ejemplo | Regla |
|---|---|---|---|---|
| `userId` | string | Sí | `uid_demo_001` | Debe coincidir con `request.auth.uid` |
| `routeId` | string | No | `route-sjg-2-dias` | `null` si fue generado |
| `titulo` | string | Sí | `San José de Gracia en 2 días` | 2–120 caracteres |
| `descripcion` | string | No | `Dos días entre el pueblo...` | Texto libre |
| `municipioId` | string | Sí | `sjg` | Debe existir |
| `fecha` | timestamp | Sí | `2026-12-05T09:00:00Z` | Fecha de inicio |
| `dias` | int | Sí | `2` | 1–15 |
| `presupuesto` | double | Sí | `1200.0` | ≥ 0 |
| `intereses` | array&lt;string&gt; | No | `["naturaleza", "cultura"]` | IDs de categorías |
| `paradas` | array&lt;map&gt; | Sí | Ver estructura de `routes.paradas[]` | Snapshot completo |
| `costoTotal` | double | Sí | `320.0` | ≥ 0 |
| `duracionTotalMin` | int | Sí | `900` | ≥ 0 |
| `origen` | string | Sí | `ruta` | `ruta` o `generado` |
| `offlinePackStatus` | string | Sí | `descargado` | `descargado`, `pendiente`, `no_descargado` |
| `creadoEn` | timestamp | Sí | `2026-11-28T18:00:00Z` | `serverTimestamp()` |
| `actualizadoEn` | timestamp | Sí | `2026-11-28T18:00:00Z` | `serverTimestamp()` |

**Diferencia clave:**

| `routes` | `itineraries` |
|---|---|
| Plantilla pública, curada o compartida | Copia privada del usuario |
| Tiene autor, portada y calificación | Pertenece a `userId` |
| Se consulta en Inicio/Directorio | Se guarda en Room y se consulta en Itinerarios |
| El botón “Guardar itinerario” la copia | Es el resultado de esa copia o de una generación |

### 4.7 `savedIds[]` y “Guardados”

- `users.savedIds[]` guarda **favoritos** de POIs y rutas, no itinerarios.
- Los IDs llevan prefijo para distinguir el tipo: `poi-presa-calles`, `route-sjg-2-dias`.
- En Room se reflejan en la tabla `saved_items`.
- El botón **Guardar** de la ficha de POI y del detalle de ruta actualiza `savedIds` con `arrayUnion`/`arrayRemove`.
- El botón **Guardar itinerario** crea un documento en `itineraries` y su copia en Room; no usa `savedIds`.





## 5. Equipo y responsabilidades

| Integrante | Nombre | Rol | Carpetas propias | Suplente |
|---|---|---|---|---|
| 1 | Suarez Licea Jesus | Líder Android: proyecto base, sesión, navegación e integración | `navigation/`, `auth/`, `di/`, `MainActivity` | 5 |
| 2 | Jiménez Saldivar Edgar Miguel | Catálogo: directorio, filtros, ficha de lugar, contacto, mapa | `feature/catalog/`, `feature/map/` | 3 |
| 3 | Luna Hernández Jonathan Elías | Itinerarios y modo sin conexión (Room, WorkManager) | `feature/itineraries/`, `data/local/` | 2 |
| 4 | Garcia Castorena Jose Guadalupe | Firebase: configuración, reglas, índices y seed | `firebase/`, `scripts/seed/` | 1 |
| 5 | Almonaci Miranda Harold Isai | Diseño, Inicio, Cuenta, pruebas y entrega | `ui/`, `feature/home/`, `feature/account/`, `docs/` | 1 |

---

## 6. Flujo de trabajo con Git

- **`main` siempre debe compilar.** Nadie hace push directo a `main`.
- Una rama por tarea: `feature/<integrante>-<tarea>`.
- Commits pequeños y frecuentes:

```bash
git checkout main
git pull
git checkout -b feature/i2-filtros-directorio
```

Mensajes sugeridos:

```text
feat(catalog): agrega filtro por municipio
fix(itineraries): conserva paradas al guardar sin red
docs(spec): actualiza contrato de rutas
```

