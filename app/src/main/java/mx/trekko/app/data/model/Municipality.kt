package mx.trekko.app.data.model

data class Municipality(
    val id: String = "",
    val nombre: String = "",
    val latitud: Double = 0.0,
    val longitud: Double = 0.0,
    val estado: String = "",
    val activo: Boolean = true,
    val orden: Int = 0
)
