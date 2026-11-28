# Trekko

App Android de turismo hecha con **Kotlin + Jetpack Compose + Firebase**.

**Recorrido principal:** registro/login → Inicio → directorio de lugares con filtros → ficha del lugar (llamada y WhatsApp) → generador de itinerario con costo y duración → guardar → consultar sin internet.

---

## Índice

1. [Requisitos](#1-requisitos)
2. [Cómo correr el proyecto](#2-cómo-correr-el-proyecto)
3. [Estructura del repositorio](#5-estructura-del-repositorio)
4. [Flujo de trabajo con Git](#6-flujo-de-trabajo-con-git)
5. [Equipo y responsabilidades](#7-equipo-y-responsabilidades)

---

## 1. Requisitos

- Android Studio (versión estable reciente) con el SDK de Android instalado.
- JDK incluido con Android Studio.
- Un emulador o un teléfono con depuración USB activada.
- Git.

## 2. Cómo correr el proyecto

```bash
git clone <URL-DEL-REPOSITORIO>
cd Trekko
```

1. Abre la carpeta con Android Studio y espera a que termine la sincronización de Gradle.
2. Coloca el archivo `google-services.json` en `app/` (ver sección 3).
3. Selecciona un emulador o teléfono y presiona **Run ▶**.


## 3. Estructura del repositorio

```text
Trekko/
├── app/src/main/java/mx/trekko/app/
│   ├── MainActivity.kt            (Integrante 1)
│   ├── navigation/                (Integrante 1)
│   ├── auth/                      (Integrante 1)
│   ├── di/                        (Integrante 1)
│   ├── data/
│   │   ├── model/                 (contrato de datos: Integrantes 4 y 1)
│   │   ├── remote/                (Firestore)
│   │   └── local/                 (Room: Integrante 3)
│   ├── ui/                        (tema y componentes: Integrante 5)
│   └── feature/
│       ├── home/                  (Integrante 5)
│       ├── profile/               (Integrante 5)
│       ├── catalog/               (Integrante 2)
│       ├── map/                   (Integrante 2)
│       └── itineraries/           (Integrante 3)
├── firebase/                      (Integrante 4)
├── scripts/seed/                  (Integrante 4)
├── docs/                          (Integrante 5)
└── README.md
```

**Archivos compartidos** (`build.gradle.kts`, `libs.versions.toml`, `AndroidManifest.xml`, rutas de navegación): solo los modifica el Integrante 1. Si necesitas una dependencia o un permiso nuevo, pídelo explicando qué librería y para qué.

### Colecciones de Firestore

| Colección | Campos principales |
|---|---|
| `users/{uid}` | nombre, correo, modo, fechaCreacion |
| `categories/{id}` | nombre, icono |
| `municipalities/{id}` | nombre, latitud, longitud |
| `pois/{id}` | nombre, categoriaId, municipioId, descripcion, direccion, latitud, longitud, horario, costo, duracionEstimadaMin, telefono, whatsapp, fotos[], publicado |
| `routes/{id}` | nombre, municipioId, poiIds[], costoTotal, duracionTotal |
| `itineraries/{id}` | userId, municipioId, fecha, presupuesto, intereses[], paradas[], costoTotal, duracionTotalMin, creadoEn, actualizadoEn |


## 4. Flujo de trabajo con Git

- **`main` siempre debe compilar.** Nadie hace push directo a `main`.
- Una rama por tarea: `feature/<integrante>-<tarea>`, por ejemplo `feature/i2-filtros-directorio`.


```bash
git checkout main
git pull
git checkout feature/i2-filtros-directorio
git merge main
```

Commits pequeños y frecuentes con mensajes claros:
    - `feat(catalog): agrega filtro por municipio`
    - `fix(auth): corrige cierre de sesión`


## 5. Equipo y responsabilidades

| Integrante | Nombre | No. Ctrl. | Rol | Carpetas propias | Suplente |
|---|-----|-|-------------------|---|---|---|
| 1 | Suarez Licea Jesus | 24150047             | Líder Android: proyecto base, sesión, navegación e integración | `navigation/`, `auth/`, `di/`, `MainActivity` | 5 |
| 2 | Jiménez Saldivar Edgar Miguel | 23151211             | Catálogo: directorio, filtros, ficha de lugar, contacto, mapa | `feature/catalog/`, `feature/map/` | 3 |
| 3 | Luna Hernández Jonathan Elías | 21151088             | Itinerarios y modo sin conexión (Room) | `feature/itineraries/`, `data/local/` | 2 |
| 4 | Garcia Castorena Jose Guadalupe | 24150042             | Firebase: configuración, datos de prueba y reglas | `firebase/`, `scripts/seed/` | 1 |
| 5 | Almonaci Miranda Harold Isai | 24150239             | Diseño, Inicio, Perfil, pruebas y entrega | `ui/`, `feature/home/`, `feature/profile/`, `docs/` | 1 |
