package mx.trekko.app.navigation

import androidx.compose.runtime.Composable

@Composable
fun TrekkoAppRoot(sessionState: SessionState) {
    when (sessionState) {
        SessionState.Loading -> SplashScreen()
        SessionState.LoggedOut -> AuthNavHost()
        is SessionState.LoggedIn -> MainNavHost(sessionState)
    }
}
