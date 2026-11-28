package mx.trekko.app.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import mx.trekko.app.auth.LoginScreen
import mx.trekko.app.auth.RegisterScreen

@Composable
fun AuthNavHost() {
    val backStack = rememberNavBackStack(LoginRoute)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<LoginRoute> {
                LoginScreen(
                    onRegisterClick = { backStack.add(RegisterRoute) }
                )
            }
            entry<RegisterRoute> {
                RegisterScreen(
                    onLoginClick = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}
