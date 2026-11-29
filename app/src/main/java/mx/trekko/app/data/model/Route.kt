package mx.trekko.app.data.model

data class Route(
    val id: String = "",
    val titulo: String = "",
    val descripcion: String = "",
    val categoriaId: String = "",
    val municipioId: String = "",
    val dias: Int = 1,
    val duracionMin: Int = 0,
    val duracionMaxMin: Int? = null,
    val costoTotal: Double = 0.0,
    val calificacion: Double = 0.0,
    val autorNombre: String = "",
    val autorHandle: String = "",
    val portadaUrl: String = "",
    val paradas: List<ItineraryStop> = emptyList(),
    val tipo: String = "trekko_original",
    val publicado: Boolean = true,
    val creadoEn: Long = 0L,
    val actualizadoEn: Long = 0L
)
