package mx.trekko.app.data.repository

data class ItineraryRequest(
    val userId: String,
    val municipioId: String,
    val fecha: Long,
    val presupuesto: Double,
    val intereses: List<String> = emptyList()
)
