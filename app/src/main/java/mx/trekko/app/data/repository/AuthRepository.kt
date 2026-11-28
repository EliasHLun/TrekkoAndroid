package mx.trekko.app.data.repository

import kotlinx.coroutines.flow.Flow
import mx.trekko.app.auth.AuthSession

interface AuthRepository {
    val session: Flow<AuthSession?>
    suspend fun signIn(email: String, password: String): Result<Unit>
    suspend fun signUp(nombre: String, email: String, password: String): Result<Unit>
    suspend fun signOut()
}
