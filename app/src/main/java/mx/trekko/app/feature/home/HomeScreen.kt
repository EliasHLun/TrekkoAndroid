package mx.trekko.app.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mx.trekko.app.common.UiState
import mx.trekko.app.data.fake.DemoData
import mx.trekko.app.navigation.SessionState
import mx.trekko.app.ui.components.TrekkoEmptyView
import mx.trekko.app.ui.components.TrekkoPoiCard
import mx.trekko.app.ui.components.TrekkoRouteCard
import mx.trekko.app.ui.components.TrekkoSectionHeader
import mx.trekko.app.ui.components.TrekkoUiStateHost
import mx.trekko.app.ui.theme.TrekkoDimens
import mx.trekko.app.ui.theme.TrekkoTheme

@Composable
fun HomeScreen(
    session: SessionState.LoggedIn,
    onCatalog: () -> Unit,
    onItineraries: () -> Unit,
    onProfile: () -> Unit,
    onPoiClick: (String) -> Unit = { onCatalog() },
    onRouteClick: (String) -> Unit = { onItineraries() },
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(session.userId) {
        viewModel.observeUser(session.userId)
    }

    HomeScreenContent(
        userName = session.nombre,
        uiState = uiState,
        onRetry = viewModel::loadHome,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onSelectMunicipality = viewModel::onSelectMunicipality,
        onSelectCategory = viewModel::onSelectCategory,
        onClearFilters = viewModel::clearFilters,
        onToggleSaved = viewModel::onToggleSaved,
        onCatalog = onCatalog,
        onItineraries = onItineraries,
        onProfile = onProfile,
        onPoiClick = onPoiClick,
        onRouteClick = onRouteClick
    )
}

@Composable
fun HomeScreenContent(
    userName: String,
    uiState: UiState<HomeContent>,
    onRetry: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onSelectMunicipality: (String?) -> Unit,
    onSelectCategory: (String?) -> Unit,
    onClearFilters: () -> Unit,
    onToggleSaved: (String) -> Unit,
    onCatalog: () -> Unit,
    onItineraries: () -> Unit,
    onProfile: () -> Unit,
    onPoiClick: (String) -> Unit,
    onRouteClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        TrekkoUiStateHost(
            state = uiState,
            emptyTitle = "Sin destinos disponibles",
            emptyDescription = "Aún no hay lugares publicados para mostrar en Inicio.",
            onRetry = onRetry,
            loadingMessage = "Cargando destinos de Aguascalientes...",
            modifier = Modifier.fillMaxSize()
        ) { content ->
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(TrekkoDimens.SectionSpacing)
            ) {
                item(key = "header") {
                    HomeHeader(
                        userName = userName,
                        onProfile = onProfile,
                        modifier = Modifier.padding(horizontal = TrekkoDimens.ScreenHorizontalPadding)
                    )
                }

                item(key = "search") {
                    OutlinedTextField(
                        value = content.searchQuery,
                        onValueChange = onSearchQueryChange,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = TrekkoDimens.ScreenHorizontalPadding),
                        placeholder = { Text("Buscar destinos, pueblos o rutas...") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Buscar"
                            )
                        },
                        trailingIcon = {
                            if (content.searchQuery.isNotBlank()) {
                                IconButton(
                                    onClick = { onSearchQueryChange("") },
                                    modifier = Modifier.size(TrekkoDimens.MinTouchTarget)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Limpiar búsqueda"
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(TrekkoDimens.ButtonCornerRadius)
                    )
                }

                item(key = "quick_actions") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = TrekkoDimens.ScreenHorizontalPadding),
                        horizontalArrangement = Arrangement.spacedBy(TrekkoDimens.ItemSpacing)
                    ) {
                        QuickActionCard(
                            title = "Directorio",
                            subtitle = "Explorar POIs",
                            icon = Icons.AutoMirrored.Filled.List,
                            onClick = onCatalog,
                            modifier = Modifier.weight(1f)
                        )
                        QuickActionCard(
                            title = "Itinerarios",
                            subtitle = "Planear viaje",
                            icon = Icons.Default.Star,
                            onClick = onItineraries,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                if (content.municipalities.isNotEmpty()) {
                    item(key = "municipalities") {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Pueblos y municipios",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = TrekkoDimens.ScreenHorizontalPadding)
                            )
                            LazyRow(
                                contentPadding = PaddingValues(horizontal = TrekkoDimens.ScreenHorizontalPadding),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                item(key = "mun_all") {
                                    FilterChip(
                                        selected = content.selectedMunicipalityId == null,
                                        onClick = { onSelectMunicipality(null) },
                                        label = { Text("Todos") }
                                    )
                                }
                                items(content.municipalities, key = { it.id }) { municipality ->
                                    FilterChip(
                                        selected = content.selectedMunicipalityId == municipality.id,
                                        onClick = { onSelectMunicipality(municipality.id) },
                                        label = { Text(municipality.nombre) }
                                    )
                                }
                            }
                        }
                    }
                }

                if (content.categories.isNotEmpty()) {
                    item(key = "categories") {
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = TrekkoDimens.ScreenHorizontalPadding),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            item(key = "cat_all") {
                                FilterChip(
                                    selected = content.selectedCategoryId == null,
                                    onClick = { onSelectCategory(null) },
                                    label = { Text("Todas las categorías") }
                                )
                            }
                            items(content.categories, key = { it.id }) { category ->
                                FilterChip(
                                    selected = content.selectedCategoryId == category.id,
                                    onClick = { onSelectCategory(category.id) },
                                    label = { Text(category.nombre) }
                                )
                            }
                        }
                    }
                }

                if (!content.hasAnyResults && content.hasActiveFilters) {
                    item(key = "empty_filters") {
                        TrekkoEmptyView(
                            title = "Sin coincidencias",
                            description = "No encontramos lugares ni rutas con los filtros seleccionados.",
                            actionLabel = "Limpiar filtros",
                            onAction = onClearFilters
                        )
                    }
                } else {
                    if (content.featuredPois.isNotEmpty()) {
                        item(key = "featured_section") {
                            Column(verticalArrangement = Arrangement.spacedBy(TrekkoDimens.ItemSpacing)) {
                                TrekkoSectionHeader(
                                    title = "Destacados",
                                    subtitle = "Imperdibles en Aguascalientes",
                                    actionLabel = "Ver todo",
                                    onAction = onCatalog,
                                    modifier = Modifier.padding(horizontal = TrekkoDimens.ScreenHorizontalPadding)
                                )
                                LazyRow(
                                    contentPadding = PaddingValues(horizontal = TrekkoDimens.ScreenHorizontalPadding),
                                    horizontalArrangement = Arrangement.spacedBy(TrekkoDimens.ItemSpacing)
                                ) {
                                    items(content.featuredPois, key = { it.id }) { poi ->
                                        TrekkoPoiCard(
                                            poi = poi,
                                            categoryLabel = content.categoryNames[poi.categoriaId]
                                                ?: poi.categoriaId,
                                            municipalityLabel = content.municipalityNames[poi.municipioId]
                                                ?: poi.municipioId,
                                            isSaved = poi.id in content.savedIds,
                                            onToggleSave = { onToggleSaved(poi.id) },
                                            onClick = { onPoiClick(poi.id) },
                                            modifier = Modifier.width(280.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (content.routes.isNotEmpty()) {
                        item(key = "routes_header") {
                            TrekkoSectionHeader(
                                title = "Rutas recomendadas",
                                subtitle = "Ordenadas por calificación",
                                actionLabel = "Itinerarios",
                                onAction = onItineraries,
                                modifier = Modifier.padding(horizontal = TrekkoDimens.ScreenHorizontalPadding)
                            )
                        }
                        items(content.routes, key = { it.id }) { route ->
                            TrekkoRouteCard(
                                route = route,
                                municipalityLabel = content.municipalityNames[route.municipioId]
                                    ?: route.municipioId,
                                isSaved = route.id in content.savedIds,
                                onToggleSave = { onToggleSaved(route.id) },
                                onClick = { onRouteClick(route.id) },
                                modifier = Modifier.padding(horizontal = TrekkoDimens.ScreenHorizontalPadding)
                            )
                        }
                    }

                    if (content.lodgingPois.isNotEmpty()) {
                        item(key = "lodging_header") {
                            TrekkoSectionHeader(
                                title = "Hospedajes",
                                subtitle = "Estancias para tu escapada",
                                actionLabel = "Directorio",
                                onAction = onCatalog,
                                modifier = Modifier.padding(horizontal = TrekkoDimens.ScreenHorizontalPadding)
                            )
                        }
                        items(content.lodgingPois, key = { it.id }) { poi ->
                            TrekkoPoiCard(
                                poi = poi,
                                categoryLabel = content.categoryNames[poi.categoriaId]
                                    ?: "Hospedaje",
                                municipalityLabel = content.municipalityNames[poi.municipioId]
                                    ?: poi.municipioId,
                                isSaved = poi.id in content.savedIds,
                                onToggleSave = { onToggleSaved(poi.id) },
                                onClick = { onPoiClick(poi.id) },
                                modifier = Modifier.padding(horizontal = TrekkoDimens.ScreenHorizontalPadding)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeHeader(
    userName: String,
    onProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    val firstName = userName.trim().substringBefore(" ").ifBlank { "Explorador" }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Hola, $firstName",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Aguascalientes y sus Pueblos Mágicos",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            IconButton(
                onClick = onProfile,
                modifier = Modifier.size(TrekkoDimens.MinTouchTarget)
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Ir a mi cuenta",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.defaultMinSize(minHeight = 64.dp),
        shape = RoundedCornerShape(TrekkoDimens.CardCornerRadius),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Home - Claro")
@Composable
private fun HomeScreenLightPreview() {
    val previewContent = HomeContent(
        municipalities = DemoData.municipalities,
        categories = DemoData.categories,
        featuredPois = DemoData.pois.filter { it.categoriaId != "hospedaje" }.take(4),
        lodgingPois = DemoData.pois.filter { it.categoriaId == "hospedaje" },
        routes = HomeRoutesCatalog.defaultRoutes,
        savedIds = setOf("poi-presa-calles", "route-sjg-2-dias"),
        categoryNames = DemoData.categories.associate { it.id to it.nombre },
        municipalityNames = DemoData.municipalities.associate { it.id to it.nombre }
    )

    TrekkoTheme(darkTheme = false) {
        HomeScreenContent(
            userName = "Harold Isai",
            uiState = UiState.Success(previewContent),
            onRetry = {},
            onSearchQueryChange = {},
            onSelectMunicipality = {},
            onSelectCategory = {},
            onClearFilters = {},
            onToggleSaved = {},
            onCatalog = {},
            onItineraries = {},
            onProfile = {},
            onPoiClick = {},
            onRouteClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Home - Oscuro")
@Composable
private fun HomeScreenDarkPreview() {
    val previewContent = HomeContent(
        municipalities = DemoData.municipalities,
        categories = DemoData.categories,
        featuredPois = DemoData.pois.filter { it.categoriaId != "hospedaje" }.take(3),
        lodgingPois = DemoData.pois.filter { it.categoriaId == "hospedaje" },
        routes = HomeRoutesCatalog.defaultRoutes.take(2),
        savedIds = setOf("poi-cristo-roto"),
        categoryNames = DemoData.categories.associate { it.id to it.nombre },
        municipalityNames = DemoData.municipalities.associate { it.id to it.nombre }
    )

    TrekkoTheme(darkTheme = true) {
        HomeScreenContent(
            userName = "Harold Isai",
            uiState = UiState.Success(previewContent),
            onRetry = {},
            onSearchQueryChange = {},
            onSelectMunicipality = {},
            onSelectCategory = {},
            onClearFilters = {},
            onToggleSaved = {},
            onCatalog = {},
            onItineraries = {},
            onProfile = {},
            onPoiClick = {},
            onRouteClick = {}
        )
    }
}