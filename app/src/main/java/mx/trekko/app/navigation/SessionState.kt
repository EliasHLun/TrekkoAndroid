package mx.trekko.app.navigation

sealed interface SessionState {
    data object Loading : SessionState
    data object LoggedOut : SessionState
    data class LoggedIn(
        val userId: String,
        val nombre: String,
        val correo: String
    ) : SessionState
}
