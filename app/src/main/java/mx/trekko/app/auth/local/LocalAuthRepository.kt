package mx.trekko.app.auth.local

import java.security.MessageDigest
import java.util.UUID
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import mx.trekko.app.auth.AuthSession
import mx.trekko.app.auth.DemoCredentials
import mx.trekko.app.auth.SessionStore
import mx.trekko.app.common.AppError
import mx.trekko.app.common.Validators
import mx.trekko.app.data.repository.AuthRepository
import mx.trekko.app.data.repository.UserRepository

class LocalAuthRepository @Inject constructor(
    private val store: SessionStore,
    private val userRepository: UserRepository
) : AuthRepository {

    override val session: Flow<AuthSession?> = store.session

    override suspend fun signIn(email: String, password: String): Result<Unit> =
        withContext(Dispatchers.IO) {
            val normalizedEmail = email.trim().lowercase()
            val account = store.getAccount()

            val isValid = when {
                normalizedEmail == DemoCredentials.EMAIL &&
                    password == DemoCredentials.PASSWORD -> true

                account != null &&
                    account.correo == normalizedEmail &&
                    account.passwordHash == hash(password) -> true

                else -> false
            }

            if (!isValid) {
                return@withContext Result.failure(AppError.InvalidCredentials())
            }

            val session = if (normalizedEmail == DemoCredentials.EMAIL) {
                AuthSession(
                    userId = DemoCredentials.USER_ID,
                    nombre = DemoCredentials.NAME,
                    correo = DemoCredentials.EMAIL
                )
            } else {
                AuthSession(
                    userId = account!!.userId,
                    nombre = account.nombre,
                    correo = account.correo
                )
            }

            store.saveSession(session)
            userRepository.ensureProfile(session.userId, session.nombre, session.correo)
            Result.success(Unit)
        }

    override suspend fun signUp(
        nombre: String,
        email: String,
        password: String
    ): Result<Unit> = withContext(Dispatchers.IO) {
        val cleanName = nombre.trim()
        val normalizedEmail = email.trim().lowercase()

        if (!Validators.isValidName(cleanName)) {
            return@withContext Result.failure(AppError.InvalidName())
        }
        if (!Validators.isValidEmail(normalizedEmail)) {
            return@withContext Result.failure(AppError.InvalidEmail())
        }
        if (!Validators.isValidPassword(password)) {
            return@withContext Result.failure(AppError.WeakPassword())
        }

        val existing = store.getAccount()
        if (normalizedEmail == DemoCredentials.EMAIL || existing?.correo == normalizedEmail) {
            return@withContext Result.failure(AppError.EmailInUse())
        }

        val account = LocalAccount(
            userId = UUID.randomUUID().toString(),
            nombre = cleanName,
            correo = normalizedEmail,
            passwordHash = hash(password)
        )

        store.saveAccount(account)
        userRepository.ensureProfile(account.userId, account.nombre, account.correo)
        Result.success(Unit)
    }

    override suspend fun signOut() {
        store.clearSession()
    }

    private fun hash(value: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest(value.toByteArray(Charsets.UTF_8))
            .joinToString("") { byte -> "%02x".format(byte) }
}
