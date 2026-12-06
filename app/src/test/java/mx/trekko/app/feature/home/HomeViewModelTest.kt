package mx.trekko.app.feature.home

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import mx.trekko.app.common.UiState
import mx.trekko.app.data.fake.FakeCatalogRepository
import mx.trekko.app.data.fake.FakeUserRepository
import mx.trekko.app.ui.components.formatPoiCost
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun loadHome_emiteDestacadosHospedajesYRutasOrdenadas() = runTest {
        val viewModel = HomeViewModel(
            catalogRepository = FakeCatalogRepository(),
            userRepository = FakeUserRepository()
        )

        val state = viewModel.uiState.value
        assertTrue(state is UiState.Success)
        val content = (state as UiState.Success).data

        assertTrue(content.featuredPois.isNotEmpty())
        assertTrue(content.lodgingPois.isNotEmpty())
        assertTrue(content.lodgingPois.all { it.categoriaId == "hospedaje" })
        assertTrue(content.routes.isNotEmpty())

        val ratings = content.routes.map { it.calificacion }
        assertEquals(ratings.sortedDescending(), ratings)
    }

    @Test
    fun filtrosYLimpieza_actualizanResultadosCorrectamente() = runTest {
        val viewModel = HomeViewModel(
            catalogRepository = FakeCatalogRepository(),
            userRepository = FakeUserRepository()
        )

        viewModel.onSelectMunicipality("sjg")
        val filtered = (viewModel.uiState.value as UiState.Success).data
        assertEquals("sjg", filtered.selectedMunicipalityId)
        assertTrue(filtered.featuredPois.all { it.municipioId == "sjg" })
        assertTrue(filtered.routes.all { it.municipioId == "sjg" })

        viewModel.onSearchQueryChange("texto-inexistente-xyz")
        val emptyMatch = (viewModel.uiState.value as UiState.Success).data
        assertFalse(emptyMatch.hasAnyResults)
        assertTrue(emptyMatch.hasActiveFilters)

        viewModel.clearFilters()
        val restored = (viewModel.uiState.value as UiState.Success).data
        assertFalse(restored.hasActiveFilters)
        assertTrue(restored.hasAnyResults)
    }

    @Test
    fun onToggleSaved_agregaYQuitaFavoritoLocal() = runTest {
        val viewModel = HomeViewModel(
            catalogRepository = FakeCatalogRepository(),
            userRepository = FakeUserRepository()
        )

        val poiId = "poi-presa-calles"
        viewModel.onToggleSaved(poiId)
        assertTrue(poiId in (viewModel.uiState.value as UiState.Success).data.savedIds)

        viewModel.onToggleSaved(poiId)
        assertFalse(poiId in (viewModel.uiState.value as UiState.Success).data.savedIds)
    }

    @Test
    fun formatPoiCost_manejaGratisYUnidades() {
        assertEquals("Gratis", formatPoiCost(0.0, "Gratis"))
        assertEquals("Gratis", formatPoiCost(0.0, "promedio"))
        assertTrue(formatPoiCost(1500.0, "/ noche").endsWith("/ noche"))
    }
}