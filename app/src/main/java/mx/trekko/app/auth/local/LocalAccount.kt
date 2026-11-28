package mx.trekko.app.auth.local

data class LocalAccount(
    val userId: String,
    val nombre: String,
    val correo: String,
    val passwordHash: String
)
