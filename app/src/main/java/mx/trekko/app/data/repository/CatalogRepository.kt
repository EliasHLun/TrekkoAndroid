package mx.trekko.app.data.repository

import kotlinx.coroutines.flow.Flow
import mx.trekko.app.data.model.Category
import mx.trekko.app.data.model.Municipality
import mx.trekko.app.data.model.Poi

interface CatalogRepository {
    fun observePois(filters: CatalogFilters): Flow<List<Poi>>
    suspend fun getPoi(id: String): Result<Poi>
    suspend fun getCategories(): List<Category>
    suspend fun getMunicipalities(): List<Municipality>
}
