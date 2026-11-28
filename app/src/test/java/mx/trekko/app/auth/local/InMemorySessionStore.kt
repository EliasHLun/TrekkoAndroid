package mx.trekko.app.auth.local

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mx.trekko.app.auth.AuthSession
import mx.trekko.app.auth.SessionStore

class InMemorySessionStore : SessionStore {

    private val _session = MutableStateFlow<AuthSession?>(null)
    override val session: Flow<AuthSession?> = _session.asStateFlow()

    private var account: LocalAccount? = null

    override suspend fun saveAccount(account: LocalAccount) {
        this.account = account
        _session.value = AuthSession(
            userId = account.userId,
            nombre = account.nombre,
            correo = account.correo
        )
    }

    override suspend fun saveSession(session: AuthSession) {
        _session.value = session
    }

    override suspend fun clearSession() {
        _session.value = null
    }

    override suspend fun getAccount(): LocalAccount? = account
}
