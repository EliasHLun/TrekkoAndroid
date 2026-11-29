package mx.trekko.app.data.model

data class UserProfile(
    val uid: String = "",
    val nombre: String = "",
    val correo: String = "",
    val modo: String = "explorador",
    val savedIds: List<String> = emptyList(),
    val fechaCreacion: Long = 0L,
    val fechaActualizacion: Long = 0L
)
