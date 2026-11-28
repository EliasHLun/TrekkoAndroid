package mx.trekko.app.common

sealed class AppError(message: String) : Exception(message) {
    class Network : AppError("Sin conexión. Revisa tu red e intenta de nuevo.")
    class InvalidCredentials : AppError("Correo o contraseña incorrectos.")
    class EmailInUse : AppError("Ya existe una cuenta con este correo.")
    class WeakPassword : AppError("La contraseña debe tener al menos 6 caracteres.")
    class InvalidEmail : AppError("Ingresa un correo válido.")
    class InvalidName : AppError("Escribe un nombre válido.")
    class TooManyRequests : AppError("Demasiados intentos. Espera un momento.")
    class NotFound : AppError("No se encontró la información.")
    class Permission : AppError("No tienes permiso para realizar esta acción.")
    class Unknown : AppError("Ocurrió un error. Intenta de nuevo.")
}
