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
    val unidadCosto: String = "promedio",
    val duracionEstimadaMin: Int = 0,
    val telefono: String = "",
    val whatsapp: String = "",
    val fotos: List<String> = emptyList(),
    val calificacion: Double = 0.0,
    val autorNombre: String = "",
    val autorHandle: String = "",
    val publicado: Boolean = true,
    val destacado: Boolean = false,
    val creadoEn: Long = 0L,
    val actualizadoEn: Long = 0L
)
