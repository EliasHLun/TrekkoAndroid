package mx.trekko.app.auth

import kotlinx.coroutines.flow.Flow
import mx.trekko.app.auth.local.LocalAccount

interface SessionStore {
    val session: Flow<AuthSession?>
    suspend fun saveAccount(account: LocalAccount)
    suspend fun saveSession(session: AuthSession)
    suspend fun clearSession()
    suspend fun getAccount(): LocalAccount?
}
