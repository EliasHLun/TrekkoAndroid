package mx.trekko.app.data.model

data class Poi(
    val id: String = "",
    val nombre: String = "",
    val categoriaId: String = "",
    val municipioId: String = "",
    val descripcion: String = "",
    val direccion: String = "",
    val latitud: Double = 0.0,
    val longitud: Double = 0.0,
    val horario: String = "",
    val costo: Double = 0.0,
    val duracionEstimadaMin: Int = 0,
    val telefono: String = "",
    val whatsapp: String = "",
    val fotos: List<String> = emptyList(),
    val publicado: Boolean = true
)
