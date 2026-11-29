package mx.trekko.app.data.model

data class ItineraryStop(
    val poiId: String = "",
    val dia: Int = 1,
    val orden: Int = 0,
    val horaInicio: String = "09:00",
    val duracionMin: Int = 0,
    val costo: Double = 0.0,
    val poiNombre: String = "",
    val poiDescripcion: String = "",
    val poiFoto: String = "",
    val latitud: Double = 0.0,
    val longitud: Double = 0.0,
    val nota: String = ""
)
