package mx.trekko.app.data.fake

import mx.trekko.app.data.model.Category
import mx.trekko.app.data.model.Municipality
import mx.trekko.app.data.model.Poi

object DemoData {

    val municipalities = listOf(
        Municipality("ags", "Aguascalientes", 21.8853, -102.2916, "Aguascalientes", true, 1),
        Municipality("cal", "Calvillo", 21.8469, -102.7186, "Aguascalientes", true, 2),
        Municipality("asientos", "Real de Asientos", 22.2386, -102.0903, "Aguascalientes", true, 3),
        Municipality("sjg", "San José de Gracia", 22.1500, -102.4167, "Aguascalientes", true, 4),
        Municipality("pab", "Pabellón de Hidalgo", 22.1833, -102.3333, "Aguascalientes", true, 5)
    )

    val categories = listOf(
        Category("naturaleza", "Naturaleza", "forest", 1, true),
        Category("aventura", "Aventura", "hiking", 2, true),
        Category("cultura", "Cultura", "museum", 3, true),
        Category("gastronomia", "Gastronomía", "restaurant", 4, true),
        Category("hospedaje", "Hospedaje", "hotel", 5, true)
    )

    val pois = listOf(
        poi(
            "poi-fonda-rosa", "Fonda Rosa", "gastronomia", "cal",
            "Cocina tradicional de Calvillo con guayaba y platillos de temporada.",
            "Centro de Calvillo", 21.8469, -102.7186,
            "Lun a dom 9:00–18:00", 180.0, 60, "4491234567", "524491234567"
        ),
        poi(
            "poi-guayaba-dulce", "Guayaba Dulce", "gastronomia", "cal",
            "Dulces, conservas y pan de guayaba hecho en el pueblo.",
            "Mercado de Calvillo", 21.8475, -102.7175,
            "Lun a sáb 8:00–19:00", 120.0, 45, "4491234568", "524491234568"
        ),
        poi(
            "poi-presa-malpaso", "Presa Malpaso", "aventura", "cal",
            "Mirador, caminata y vistas a la presa. Llevar agua y protector solar.",
            "Carretera a Malpaso", 21.8900, -102.7600,
            "Mar a dom 8:00–17:00", 50.0, 120, "4491234569", "524491234569"
        ),
        poi(
            "poi-mercado-san-marcos", "Mercado de San Marcos", "gastronomia", "ags",
            "Antojitos, birria y productos locales en el corazón de la feria.",
            "Av. San Marcos, Aguascalientes", 21.8790, -102.3040,
            "Lun a dom 8:00–20:00", 150.0, 90, "4491234570", "524491234570"
        ),
        poi(
            "poi-museo-descubre", "Museo Descubre", "cultura", "ags",
            "Museo interactivo de ciencia y tecnología para toda la familia.",
            "Av. del Museo, Aguascalientes", 21.9100, -102.3100,
            "Mar a dom 10:00–18:00", 120.0, 120, "4491234571", "524491234571"
        ),
        poi(
            "poi-cafe-plaza", "Café La Plaza", "gastronomia", "ags",
            "Café de especialidad y panadería artesanal frente a la plaza.",
            "Centro de Aguascalientes", 21.8800, -102.2960,
            "Lun a dom 7:00–21:00", 90.0, 45, "4491234572", "524491234572"
        ),
        poi(
            "poi-parroquia-asientos", "Parroquia de Nuestra Señora", "cultura", "asientos",
            "Templo histórico del centro de Real de Asientos.",
            "Plaza principal, Real de Asientos", 22.2386, -102.0903,
            "Lun a dom 8:00–18:00", 0.0, 45, "4491234573", "524491234573"
        ),
        poi(
            "poi-minas-parian", "Minas del Parián", "aventura", "asientos",
            "Recorrido guiado por minas históricas y túneles.",
            "Camino a las minas, Real de Asientos", 22.2450, -102.0850,
            "Mar a dom 10:00–17:00", 80.0, 90, "4491234574", "524491234574"
        ),
        poi(
            "poi-quesos-tunel", "Quesos El Túnel", "gastronomia", "asientos",
            "Quesos artesanales y productos de la región.",
            "Carretera a Asientos", 22.2300, -102.1000,
            "Lun a sáb 9:00–18:00", 100.0, 40, "4491234575", "524491234575"
        ),
        poi(
            "poi-cristo-roto", "Cristo Roto", "cultura", "sjg",
            "Santuario con vista a la sierra y al lago.",
            "Cerro del Cristo, San José de Gracia", 22.1600, -102.4200,
            "Lun a dom 8:00–18:00", 30.0, 90, "4491234576", "524491234576"
        ),
        poi(
            "poi-presa-calles", "Presa Plutarco Elías Calles", "aventura", "sjg",
            "Paseo, pesca deportiva y miradores alrededor de la presa.",
            "Presa Calles, San José de Gracia", 22.1400, -102.4300,
            "Mar a dom 8:00–17:00", 40.0, 120, "4491234577", "524491234577"
        ),
        poi(
            "poi-artesanias-sierra", "Artesanías de la Sierra", "cultura", "sjg",
            "Textiles, madera y piezas hechas por artesanos locales.",
            "Centro de San José de Gracia", 22.1500, -102.4167,
            "Lun a sáb 9:00–18:00", 200.0, 60, "4491234578", "524491234578"
        ),
        poi(
            "poi-cabanas-sierra", "Cabañas Sierra Escondida", "hospedaje", "sjg",
            "Cabañas equipadas entre los bosques de la sierra, con vista al valle y acceso a senderos.",
            "Camino a la Sierra, San José de Gracia", 22.1550, -102.4100,
            "Recepción 8:00–20:00", 1500.0, 0, "4491234590", "524491234590",
            unidadCosto = "/ noche", calificacion = 4.6
        ),
        poi(
            "poi-hacienda-pabellon", "Hacienda de Pabellón", "cultura", "pab",
            "Casona histórica y recorrido por la ruta de la Independencia.",
            "Pabellón de Hidalgo", 22.1833, -102.3333,
            "Mar a dom 9:00–17:00", 60.0, 90, "4491234579", "524491234579"
        ),
        poi(
            "poi-ruta-pan", "Ruta del Pan", "gastronomia", "pab",
            "Pan tradicional, hornos de leña y degustación local.",
            "Centro de Pabellón de Hidalgo", 22.1840, -102.3340,
            "Lun a sáb 7:00–19:00", 120.0, 75, "4491234580", "524491234580"
        ),
        poi(
            "poi-mirador-valle", "Mirador del Valle", "aventura", "pab",
            "Mirador natural con vista al valle y la sierra.",
            "Camino al mirador, Pabellón de Hidalgo", 22.1900, -102.3400,
            "Lun a dom 7:00–18:00", 0.0, 60, "4491234581", "524491234581"
        )
    )
}

private fun poi(
    id: String,
    nombre: String,
    categoriaId: String,
    municipioId: String,
    descripcion: String,
    direccion: String,
    lat: Double,
    lng: Double,
    horario: String,
    costo: Double,
    duracion: Int,
    telefono: String,
    whatsapp: String,
    unidadCosto: String = if (costo == 0.0) "Gratis" else "promedio",
    calificacion: Double = 4.5,
    autorNombre: String = "Trekko",
    autorHandle: String = "@trekko",
    destacado: Boolean = false
): Poi = Poi(
    id = id,
    nombre = nombre,
    categoriaId = categoriaId,
    municipioId = municipioId,
    descripcion = descripcion,
    direccion = direccion,
    latitud = lat,
    longitud = lng,
    horario = horario,
    costo = costo,
    unidadCosto = unidadCosto,
    duracionEstimadaMin = duracion,
    telefono = telefono,
    whatsapp = whatsapp,
    fotos = emptyList(),
    calificacion = calificacion,
    autorNombre = autorNombre,
    autorHandle = autorHandle,
    publicado = true,
    destacado = destacado
)
