package mx.trekko.app.feature.home

import mx.trekko.app.data.model.Route

internal object HomeRoutesCatalog {

    val defaultRoutes: List<Route> = listOf(
        Route(
            id = "route-sjg-2-dias",
            titulo = "San José de Gracia en 2 días",
            descripcion = "Recorrido entre el santuario del Cristo Roto, la presa Calles, artesanías locales y cabañas en la sierra.",
            categoriaId = "naturaleza",
            municipioId = "sjg",
            dias = 2,
            duracionMin = 900,
            duracionMaxMin = 1200,
            costoTotal = 320.0,
            calificacion = 4.8,
            autorNombre = "Trekko",
            autorHandle = "@trekko",
            tipo = "trekko_original",
            publicado = true
        ),
        Route(
            id = "route-calvillo-1-dia",
            titulo = "Calvillo tradicional y Presa Malpaso",
            descripcion = "Un día completo con cocina tradicional de guayaba, mercado del pueblo y miradores en Malpaso.",
            categoriaId = "gastronomia",
            municipioId = "cal",
            dias = 1,
            duracionMin = 330,
            duracionMaxMin = 420,
            costoTotal = 350.0,
            calificacion = 4.7,
            autorNombre = "Trekko",
            autorHandle = "@trekko",
            tipo = "trekko_original",
            publicado = true
        ),
        Route(
            id = "route-asientos-minero",
            titulo = "Real de Asientos histórico y minero",
            descripcion = "Parroquia del centro, túneles históricos en Minas del Parián y degustación de quesos artesanales.",
            categoriaId = "cultura",
            municipioId = "asientos",
            dias = 1,
            duracionMin = 240,
            duracionMaxMin = 300,
            costoTotal = 180.0,
            calificacion = 4.6,
            autorNombre = "Comunidad Trekko",
            autorHandle = "@exploradoresAgs",
            tipo = "comunitaria",
            publicado = true
        ),
        Route(
            id = "route-pabellon-sabores",
            titulo = "Escapada a Pabellón de Hidalgo",
            descripcion = "Historia en la Hacienda de Pabellón, hornos de leña en la Ruta del Pan y vista desde el Mirador del Valle.",
            categoriaId = "aventura",
            municipioId = "pab",
            dias = 1,
            duracionMin = 255,
            duracionMaxMin = 315,
            costoTotal = 180.0,
            calificacion = 4.5,
            autorNombre = "Trekko",
            autorHandle = "@trekko",
            tipo = "trekko_original",
            publicado = true
        )
    )
}