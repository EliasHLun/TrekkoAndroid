package mx.trekko.app.data.model

data class Itinerary(
    val id: String = "",
    val userId: String = "",
    val routeId: String? = null,
    val titulo: String = "",
    val descripcion: String = "",
    val municipioId: String = "",
    val fecha: Long = 0L,
    val dias: Int = 1,
    val presupuesto: Double = 0.0,
    val intereses: List<String> = emptyList(),
    val paradas: List<ItineraryStop> = emptyList(),
    val costoTotal: Double = 0.0,
    val duracionTotalMin: Int = 0,
    val origen: String = "generado",
    val offlinePackStatus: String = "no_descargado",
    val creadoEn: Long = 0L,
    val actualizadoEn: Long = 0L
)
