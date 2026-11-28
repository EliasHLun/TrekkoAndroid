package mx.trekko.app.data.model

data class ItineraryStop(
    val poiId: String = "",
    val orden: Int = 0,
    val costo: Double = 0.0,
    val duracionMin: Int = 0
)
