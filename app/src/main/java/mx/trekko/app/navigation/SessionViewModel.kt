package mx.trekko.app.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import mx.trekko.app.data.repository.AuthRepository

@HiltViewModel
class SessionViewModel @Inject constructor(
    authRepository: AuthRepository
) : ViewModel() {

    val state: StateFlow<SessionState> = authRepository.session
        .map { session ->
            if (session == null) {
                SessionState.LoggedOut
            } else {
                SessionState.LoggedIn(
                    userId = session.userId,
                    nombre = session.nombre,
                    correo = session.correo
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = SessionState.Loading
        )
}
