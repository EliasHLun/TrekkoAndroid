package mx.trekko.app.auth.firebase

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.firestore.FirebaseFirestoreException
import mx.trekko.app.common.AppError

internal fun Throwable.toAppError(): AppError = when (this) {
    is FirebaseAuthInvalidCredentialsException -> AppError.InvalidCredentials()
    is FirebaseAuthInvalidUserException -> AppError.InvalidCredentials()
    is FirebaseAuthUserCollisionException -> AppError.EmailInUse()
    is FirebaseAuthWeakPasswordException -> AppError.WeakPassword()
    is FirebaseNetworkException -> AppError.Network()
    is FirebaseAuthException -> when (errorCode) {
        "ERROR_TOO_MANY_REQUESTS" -> AppError.TooManyRequests()
        else -> AppError.Unknown()
    }
    is FirebaseFirestoreException -> when (code) {
        FirebaseFirestoreException.Code.PERMISSION_DENIED -> AppError.Permission()
        FirebaseFirestoreException.Code.UNAVAILABLE -> AppError.Network()
        FirebaseFirestoreException.Code.NOT_FOUND -> AppError.NotFound()
        else -> AppError.Unknown()
    }
    else -> AppError.Unknown()
}
