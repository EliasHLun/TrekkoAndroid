package mx.trekko.app.auth.local

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import mx.trekko.app.auth.DemoCredentials
import mx.trekko.app.common.AppError
import mx.trekko.app.data.fake.FakeUserRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LocalAuthRepositoryTest {

    private lateinit var store: InMemorySessionStore
    private lateinit var repository: LocalAuthRepository

    @Before
    fun setUp() {
        store = InMemorySessionStore()
        repository = LocalAuthRepository(store, FakeUserRepository())
    }

    @Test
    fun `demo login works`() = runTest {
        val result = repository.signIn(DemoCredentials.EMAIL, DemoCredentials.PASSWORD)

        assertTrue(result.isSuccess)
        assertEquals(DemoCredentials.EMAIL, repository.session.first()?.correo)
    }

    @Test
    fun `wrong password fails`() = runTest {
        val result = repository.signIn(DemoCredentials.EMAIL, "incorrecta")

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppError.InvalidCredentials)
    }

    @Test
    fun `register and login works`() = runTest {
        val register = repository.signUp("Ana", "ana@trekko.mx", "secreto")
        assertTrue(register.isSuccess)

        repository.signOut()
        val login = repository.signIn("ana@trekko.mx", "secreto")

        assertTrue(login.isSuccess)
        assertEquals("ana@trekko.mx", repository.session.first()?.correo)
    }

    @Test
    fun `duplicate email fails`() = runTest {
        repository.signUp("Ana", "ana@trekko.mx", "secreto")
        val duplicate = repository.signUp("Otra", "ana@trekko.mx", "secreto")

        assertTrue(duplicate.isFailure)
        assertTrue(duplicate.exceptionOrNull() is AppError.EmailInUse)
    }

    @Test
    fun `logout clears session`() = runTest {
        repository.signIn(DemoCredentials.EMAIL, DemoCredentials.PASSWORD)
        repository.signOut()

        assertEquals(null, repository.session.first())
    }
}
