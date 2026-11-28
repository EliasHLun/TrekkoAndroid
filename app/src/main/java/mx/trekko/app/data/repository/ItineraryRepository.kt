package mx.trekko.app.data.repository

import kotlinx.coroutines.flow.Flow
import mx.trekko.app.data.model.Itinerary

interface ItineraryRepository {
    suspend fun generate(request: ItineraryRequest): Result<Itinerary>
    suspend fun save(itinerary: Itinerary): Result<String>
    fun observeSaved(): Flow<List<Itinerary>>
    suspend fun getById(id: String): Itinerary?
}
