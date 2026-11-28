package mx.trekko.app.auth

data class AuthSession(
    val userId: String,
    val nombre: String,
    val correo: String
)
