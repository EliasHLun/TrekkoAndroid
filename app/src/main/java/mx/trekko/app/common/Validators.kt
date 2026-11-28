package mx.trekko.app.common

object Validators {
    private val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun isValidEmail(value: String): Boolean = emailRegex.matches(value.trim())

    fun isValidPassword(value: String): Boolean = value.length >= 6

    fun isValidName(value: String): Boolean = value.trim().length in 2..60

    fun passwordsMatch(password: String, confirmation: String): Boolean = password == confirmation
}
