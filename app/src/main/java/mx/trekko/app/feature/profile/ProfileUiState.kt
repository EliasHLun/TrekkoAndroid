package mx.trekko.app.feature.profile

import mx.trekko.app.data.model.Poi
import mx.trekko.app.data.model.Route

sealed interface SavedItemUi {
    val id: String

    data class PoiItem(
        override val id: String,
        val poi: Poi,
        val categoryLabel: String,
        val municipalityLabel: String
    ) : SavedItemUi

    data class RouteItem(
        override val id: String,
        val route: Route,
        val municipalityLabel: String
    ) : SavedItemUi

    data class UnavailableItem(
        override val id: String,
        val typeLabel: String
    ) : SavedItemUi
}

data class AccountContent(
    val uid: String = "",
    val nombre: String = "",
    val correo: String = "",
    val modo: String = "explorador",
    val savedItems: List<SavedItemUi> = emptyList(),
    val savedItinerariesCount: Int = 0
) {
    val savedCount: Int
        get() = savedItems.size

    val modoLabel: String
        get() = when (modo.lowercase()) {
            "creador" -> "Creador"
            "anfitrion" -> "Anfitrión"
            else -> "Explorador"
        }
}

data class ProfileEditUiState(
    val nombreInput: String = "",
    val correo: String = "",
    val modoLabel: String = "Explorador",
    val nombreError: String? = null,
    val isSaving: Boolean = false,
    val savedSuccessfully: Boolean = false
)