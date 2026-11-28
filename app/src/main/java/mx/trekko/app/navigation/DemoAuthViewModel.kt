package mx.trekko.app.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch
import mx.trekko.app.auth.DemoCredentials
import mx.trekko.app.data.repository.AuthRepository

@HiltViewModel
class DemoAuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    fun loginDemo() {
        viewModelScope.launch {
            authRepository.signIn(DemoCredentials.EMAIL, DemoCredentials.PASSWORD)
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.signOut()
        }
    }
}
