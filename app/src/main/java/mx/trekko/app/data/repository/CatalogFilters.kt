package mx.trekko.app.data.repository

data class CatalogFilters(
    val municipioId: String? = null,
    val categoriaId: String? = null,
    val maxCosto: Double? = null,
    val texto: String = ""
)
