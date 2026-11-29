package mx.trekko.app.data.model

data class Category(
    val id: String = "",
    val nombre: String = "",
    val icono: String = "",
    val orden: Int = 0,
    val activo: Boolean = true
)
