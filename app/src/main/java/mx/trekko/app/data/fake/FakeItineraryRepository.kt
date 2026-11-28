package mx.trekko.app.data.fake

import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import mx.trekko.app.common.AppError
import mx.trekko.app.data.model.Itinerary
import mx.trekko.app.data.model.ItineraryStop
import mx.trekko.app.data.repository.ItineraryRepository
import mx.trekko.app.data.repository.ItineraryRequest

class FakeItineraryRepository @Inject constructor() : ItineraryRepository {

    private val saved = MutableStateFlow<List<Itinerary>>(emptyList())

    override suspend fun generate(request: ItineraryRequest): Result<Itinerary> {
        val candidates = DemoData.pois.filter { it.municipioId == request.municipioId }
        if (candidates.isEmpty()) return Result.failure(AppError.NotFound())

        val stops = candidates.take(4).mapIndexed { index, poi ->
            ItineraryStop(
                poiId = poi.id,
                orden = index + 1,
                costo = poi.costo,
                duracionMin = poi.duracionEstimadaMin
            )
        }

        val now = System.currentTimeMillis()
        return Result.success(
            Itinerary(
                id = "demo-$now",
                userId = request.userId,
                municipioId = request.municipioId,
                fecha = request.fecha,
                presupuesto = request.presupuesto,
                intereses = request.intereses,
                paradas = stops,
                costoTotal = stops.sumOf { it.costo },
                duracionTotalMin = stops.sumOf { it.duracionMin },
                creadoEn = now,
                actualizadoEn = now
            )
        )
    }

    override suspend fun save(itinerary: Itinerary): Result<String> {
        saved.update { current -> current + itinerary }
        return Result.success(itinerary.id)
    }

    override fun observeSaved(): Flow<List<Itinerary>> = saved.asStateFlow()

    override suspend fun getById(id: String): Itinerary? =
        saved.value.firstOrNull { it.id == id }
}
