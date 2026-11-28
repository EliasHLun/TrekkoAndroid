package mx.trekko.app.auth.firebase

import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import mx.trekko.app.data.model.UserProfile
import mx.trekko.app.data.repository.UserRepository

class FirebaseUserRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) : UserRepository {

    override fun observeProfile(uid: String): Flow<UserProfile?> = callbackFlow {
        val reference = firestore.collection("users").document(uid)
        val listener = reference.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            trySend(snapshot?.toObject(UserProfile::class.java))
        }
        awaitClose { listener.remove() }
    }

    override suspend fun ensureProfile(
        uid: String,
        nombre: String,
        correo: String
    ): Result<Unit> = try {
        val reference = firestore.collection("users").document(uid)
        val snapshot = reference.get().await()

        if (!snapshot.exists()) {
            reference.set(
                UserProfile(
                    uid = uid,
                    nombre = nombre,
                    correo = correo,
                    modo = "explorador",
                    fechaCreacion = System.currentTimeMillis()
                )
            ).await()
        }
        Result.success(Unit)
    } catch (t: Throwable) {
        Result.failure(t.toAppError())
    }
}
