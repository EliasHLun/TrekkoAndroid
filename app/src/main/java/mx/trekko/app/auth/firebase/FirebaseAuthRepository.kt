package mx.trekko.app.auth.firebase

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import javax.inject.Inject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.tasks.await
import mx.trekko.app.auth.AuthSession
import mx.trekko.app.data.repository.AuthRepository
import mx.trekko.app.data.repository.UserRepository

class FirebaseAuthRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val userRepository: UserRepository
) : AuthRepository {

    override val session: Flow<AuthSession?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            val user = firebaseAuth.currentUser
            trySend(
                user?.let {
                    AuthSession(
                        userId = it.uid,
                        nombre = it.displayName.orEmpty(),
                        correo = it.email.orEmpty()
                    )
                }
            )
        }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }.distinctUntilChanged()

    override suspend fun signIn(email: String, password: String): Result<Unit> = try {
        val result = auth.signInWithEmailAndPassword(email.trim(), password).await()
        val user = result.user ?: error("Usuario nulo")
        userRepository.ensureProfile(
            uid = user.uid,
            nombre = user.displayName.orEmpty(),
            correo = user.email.orEmpty()
        )
        Result.success(Unit)
    } catch (t: Throwable) {
        Result.failure(t.toAppError())
    }

    override suspend fun signUp(
        nombre: String,
        email: String,
        password: String
    ): Result<Unit> = try {
        val result = auth.createUserWithEmailAndPassword(email.trim(), password).await()
        val user = result.user ?: error("Usuario nulo")

        runCatching {
            val request = UserProfileChangeRequest.Builder()
                .setDisplayName(nombre.trim())
                .build()
            user.updateProfile(request).await()
        }

        userRepository.ensureProfile(
            uid = user.uid,
            nombre = nombre.trim(),
            correo = email.trim()
        )
        Result.success(Unit)
    } catch (t: Throwable) {
        Result.failure(t.toAppError())
    }

    override suspend fun signOut() {
        auth.signOut()
    }
}
