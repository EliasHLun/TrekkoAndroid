package mx.trekko.app.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import mx.trekko.app.common.Formatters
import mx.trekko.app.data.fake.DemoData

@Composable
fun LoginPlaceholderScreen(
    onRegisterClick: () -> Unit,
    viewModel: DemoAuthViewModel = hiltViewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Trekko", style = MaterialTheme.typography.headlineLarge)
        Text("En construcción", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = viewModel::loginDemo,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Entrar en modo demo")
        }
        TextButton(onClick = onRegisterClick) {
            Text("Ir a registro")
        }
        Spacer(Modifier.height(24.dp))
        Text(
            "Cuenta local: demo@trekko.mx / trekko123",
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Composable
fun RegisterPlaceholderScreen(onLoginClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Registro", style = MaterialTheme.typography.headlineSmall)
        Text("En construcción")
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onLoginClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver a login")
        }
    }
}

@Composable
fun HomePlaceholderScreen(
    session: SessionState.LoggedIn,
    onCatalog: () -> Unit,
    onItineraries: () -> Unit,
    onProfile: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Hola, ${session.nombre}", style = MaterialTheme.typography.headlineMedium)
        Text("En construcción", style = MaterialTheme.typography.labelSmall)
        Spacer(Modifier.height(8.dp))
        Button(onClick = onCatalog, modifier = Modifier.fillMaxWidth()) {
            Text("Abrir directorio")
        }
        Button(onClick = onItineraries, modifier = Modifier.fillMaxWidth()) {
            Text("Mis itinerarios")
        }
        OutlinedButton(onClick = onProfile, modifier = Modifier.fillMaxWidth()) {
            Text("Perfil")
        }
    }
}

@Composable
fun CatalogPlaceholderScreen(onPoiClick: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text("Directorio", style = MaterialTheme.typography.headlineSmall)
            Text("En construcción", style = MaterialTheme.typography.labelSmall)
        }
        items(DemoData.pois, key = { it.id }) { poi ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onPoiClick(poi.id) }
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text(poi.nombre, style = MaterialTheme.typography.titleMedium)
                    Text(
                        "${Formatters.money(poi.costo)} · " +
                            Formatters.duration(poi.duracionEstimadaMin),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
fun PoiPlaceholderScreen(poiId: String, onBack: () -> Unit) {
    val poi = DemoData.pois.firstOrNull { it.id == poiId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Volver") }
        if (poi == null) {
            Text("Lugar no encontrado")
        } else {
            Text(poi.nombre, style = MaterialTheme.typography.headlineMedium)
            Text(poi.descripcion)
            Text("Costo: ${Formatters.money(poi.costo)}")
            Text("Duración: ${Formatters.duration(poi.duracionEstimadaMin)}")
            Text("Horario: ${poi.horario}")
            Text("En construcción", style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
fun GeneratePlaceholderScreen(
    onGenerated: (String) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Generador de itinerario", style = MaterialTheme.typography.headlineSmall)
        Text("En construcción")
        Button(
            onClick = { onGenerated("demo-itinerary") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Generar itinerario demo")
        }
        TextButton(onClick = onBack) { Text("Volver") }
    }
}

@Composable
fun ResultPlaceholderScreen(itineraryId: String, onBack: () -> Unit) {
    val stops = DemoData.pois.take(4)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Itinerario demo", style = MaterialTheme.typography.headlineSmall)
        Text("ID: $itineraryId", style = MaterialTheme.typography.labelSmall)
        stops.forEach { poi ->
            Text("• ${poi.nombre} — ${Formatters.money(poi.costo)}")
        }
        Spacer(Modifier.height(8.dp))
        Text("Costo total: ${Formatters.money(stops.sumOf { it.costo })}")
        Text("Duración: ${Formatters.duration(stops.sumOf { it.duracionEstimadaMin })}")
        TextButton(onClick = onBack) { Text("Volver") }
    }
}

@Composable
fun ItinerariesPlaceholderScreen(
    onGenerate: () -> Unit,
    onOpen: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Mis itinerarios", style = MaterialTheme.typography.headlineSmall)
        Text("En construcción", style = MaterialTheme.typography.labelSmall)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onOpen("demo-itinerary") }
        ) {
            Column(Modifier.padding(12.dp)) {
                Text("Itinerario demo", style = MaterialTheme.typography.titleMedium)
                Text("Calvillo · 4 paradas")
            }
        }
        Button(onClick = onGenerate, modifier = Modifier.fillMaxWidth()) {
            Text("Generar itinerario")
        }
    }
}

@Composable
fun ProfilePlaceholderScreen(
    session: SessionState.LoggedIn,
    viewModel: DemoAuthViewModel = hiltViewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Perfil", style = MaterialTheme.typography.headlineSmall)
        Text(session.nombre, style = MaterialTheme.typography.titleLarge)
        Text(session.correo)
        Text("Modo: Explorador")
        Spacer(Modifier.height(16.dp))
        Button(onClick = viewModel::logout, modifier = Modifier.fillMaxWidth()) {
            Text("Cerrar sesión")
        }
        Text("En construcción", style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
fun MapPlaceholderScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Mapa", style = MaterialTheme.typography.headlineSmall)
        Text("En construcción")
        Text("El mapa no está disponible en modo local.")
        TextButton(onClick = onBack) { Text("Volver") }
    }
}

@Composable
fun HostPlaceholderScreen(poiId: String, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Panel de POI", style = MaterialTheme.typography.headlineSmall)
        Text("POI: $poiId")
        Text("En construcción")
        Text("El panel no está disponible en modo local.")
        TextButton(onClick = onBack) { Text("Volver") }
    }
}
