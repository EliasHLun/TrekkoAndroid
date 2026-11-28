package mx.trekko.app.auth.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import mx.trekko.app.auth.AuthSession
import mx.trekko.app.auth.SessionStore

private val Context.sessionDataStore by preferencesDataStore(name = "session")

class DataStoreSessionStore(
    private val context: Context
) : SessionStore {

    private object Keys {
        val USER_ID = stringPreferencesKey("user_id")
        val NAME = stringPreferencesKey("name")
        val EMAIL = stringPreferencesKey("email")
        val PASSWORD_HASH = stringPreferencesKey("password_hash")
        val LOGGED_IN = booleanPreferencesKey("logged_in")
    }

    override val session: Flow<AuthSession?> = context.sessionDataStore.data.map { prefs ->
        val loggedIn = prefs[Keys.LOGGED_IN] ?: false
        val userId = prefs[Keys.USER_ID]
        if (!loggedIn || userId == null) {
            null
        } else {
            AuthSession(
                userId = userId,
                nombre = prefs[Keys.NAME].orEmpty(),
                correo = prefs[Keys.EMAIL].orEmpty()
            )
        }
    }

    override suspend fun saveAccount(account: LocalAccount) {
        context.sessionDataStore.edit { prefs ->
            prefs[Keys.USER_ID] = account.userId
            prefs[Keys.NAME] = account.nombre
            prefs[Keys.EMAIL] = account.correo
            prefs[Keys.PASSWORD_HASH] = account.passwordHash
            prefs[Keys.LOGGED_IN] = true
        }
    }

    override suspend fun saveSession(session: AuthSession) {
        context.sessionDataStore.edit { prefs ->
            prefs[Keys.USER_ID] = session.userId
            prefs[Keys.NAME] = session.nombre
            prefs[Keys.EMAIL] = session.correo
            prefs[Keys.LOGGED_IN] = true
        }
    }

    override suspend fun clearSession() {
        context.sessionDataStore.edit { prefs ->
            prefs[Keys.LOGGED_IN] = false
        }
    }

    override suspend fun getAccount(): LocalAccount? {
        val prefs = context.sessionDataStore.data.first()
        val userId = prefs[Keys.USER_ID] ?: return null
        val email = prefs[Keys.EMAIL] ?: return null
        val passwordHash = prefs[Keys.PASSWORD_HASH] ?: return null
        return LocalAccount(
            userId = userId,
            nombre = prefs[Keys.NAME].orEmpty(),
            correo = email,
            passwordHash = passwordHash
        )
    }
}
