package mx.trekko.app.data.model

data class UserProfile(
    val uid: String = "",
    val nombre: String = "",
    val correo: String = "",
    val modo: String = "explorador",
    val fechaCreacion: Long = 0L
)
