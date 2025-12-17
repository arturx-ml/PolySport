package ai.polyapps.polysport.di

import ai.polyapps.polysport.data.api.PolymarketApi
import ai.polyapps.polysport.data.api.PolygonScanApi
import ai.polyapps.polysport.data.api.createHttpClient
import ai.polyapps.polysport.data.db.DatabaseDriverFactory
import ai.polyapps.polysport.data.repository.MarketRepository
import ai.polyapps.polysport.db.PolySportDatabase
import ai.polyapps.polysport.presentation.MarketsViewModel

class AppModule(
    private val databaseDriverFactory: DatabaseDriverFactory
) {
    private val httpClient by lazy { createHttpClient() }
    
    private val database by lazy {
        PolySportDatabase(databaseDriverFactory.createDriver())
    }
    
    val polymarketApi by lazy { PolymarketApi(httpClient) }
    
    val polygonScanApi by lazy { PolygonScanApi(httpClient) }
    
    val marketRepository by lazy {
        MarketRepository(polymarketApi, database)
    }
    
    fun createMarketsViewModel(): MarketsViewModel {
        return MarketsViewModel(marketRepository)
    }
}
