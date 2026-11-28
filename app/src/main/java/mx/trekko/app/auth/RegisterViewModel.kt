package mx.trekko.app.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import mx.trekko.app.common.AppError
import mx.trekko.app.common.Validators
import mx.trekko.app.data.repository.AuthRepository

data class RegisterUiState(
    val nombre: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val nombreError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmError: String? = null,
    val generalError: String? = null,
    val isLoading: Boolean = false
)

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(RegisterUiState())
    val state: StateFlow<RegisterUiState> = _state.asStateFlow()

    fun onNombreChange(value: String) {
        _state.update {
            it.copy(nombre = value, nombreError = null, generalError = null)
        }
    }

    fun onEmailChange(value: String) {
        _state.update {
            it.copy(email = value, emailError = null, generalError = null)
        }
    }

    fun onPasswordChange(value: String) {
        _state.update {
            it.copy(password = value, passwordError = null, generalError = null)
        }
    }

    fun onConfirmChange(value: String) {
        _state.update {
            it.copy(confirmPassword = value, confirmError = null, generalError = null)
        }
    }

    fun submit() {
        val current = _state.value
        if (current.isLoading) return

        val nombreError = if (!Validators.isValidName(current.nombre)) {
            "Escribe un nombre válido."
        } else {
            null
        }
        val emailError = if (!Validators.isValidEmail(current.email)) {
            "Ingresa un correo válido."
        } else {
            null
        }
        val passwordError = if (!Validators.isValidPassword(current.password)) {
            "La contraseña debe tener al menos 6 caracteres."
        } else {
            null
        }
        val confirmError = if (!Validators.passwordsMatch(
                current.password,
                current.confirmPassword
            )
        ) {
            "Las contraseñas no coinciden."
        } else {
            null
        }

        if (nombreError != null || emailError != null ||
            passwordError != null || confirmError != null
        ) {
            _state.update {
                it.copy(
                    nombreError = nombreError,
                    emailError = emailError,
                    passwordError = passwordError,
                    confirmError = confirmError
                )
            }
            return
        }

        _state.update { it.copy(isLoading = true, generalError = null) }

        viewModelScope.launch {
            val result = authRepository.signUp(
                nombre = current.nombre,
                email = current.email,
                password = current.password
            )
            if (result.isSuccess) {
                _state.update { it.copy(isLoading = false) }
            } else {
                val message = (result.exceptionOrNull() as? AppError)?.message
                    ?: "Ocurrió un error. Intenta de nuevo."
                _state.update {
                    it.copy(isLoading = false, generalError = message)
                }
            }
        }
    }
}
