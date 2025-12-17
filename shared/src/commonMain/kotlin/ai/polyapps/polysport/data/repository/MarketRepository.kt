package ai.polyapps.polysport.data.repository

import ai.polyapps.polysport.data.api.PolymarketApi
import ai.polyapps.polysport.db.MarketEntity
import ai.polyapps.polysport.db.PolySportDatabase
import ai.polyapps.polysport.domain.mapper.MarketMapper
import ai.polyapps.polysport.domain.model.Market
import ai.polyapps.polysport.util.Logger
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class MarketRepository(
    private val api: PolymarketApi,
    private val database: PolySportDatabase
) {
    private val queries = database.marketQueries
    
    suspend fun getMarkets(forceRefresh: Boolean = false): Flow<Result<List<Market>>> = flow {
        Logger.d("getMarkets: Starting (forceRefresh=$forceRefresh)")
        
        // First emit cached data
        val cached = queries.getAllMarkets().executeAsList()
        Logger.d("getMarkets: Found ${cached.size} cached markets")
        if (cached.isNotEmpty() && !forceRefresh) {
            Logger.d("getMarkets: Emitting cached data")
            emit(Result.success(cached.map { entity -> entity.toDomain() }))
        }
        
        // Fetch fresh data from API
        Logger.d("getMarkets: Fetching from API...")
        val result = api.getSportsEvents(limit = 100)
        result.fold(
            onSuccess = { events ->
                Logger.d("getMarkets: Received ${events.size} events from API")
                val markets = events.flatMap { event ->
                    MarketMapper.fromEvent(event)
                }
                Logger.d("getMarkets: Mapped to ${markets.size} markets")
                
                // Cache to database
                val now = System.currentTimeMillis()
                markets.forEach { market ->
                    queries.insertMarket(
                        id = market.id,
                        conditionId = market.conditionId,
                        title = market.title,
                        description = market.description,
                        sport = market.sport,
                        event = market.event,
                        yesProb = market.yesProb.toLong(),
                        noProb = market.noProb.toLong(),
                        volume24h = market.volume24h,
                        volumeNum = market.volumeNum,
                        liquidity = market.liquidity,
                        liquidityNum = market.liquidityNum,
                        resolveDate = market.resolveDate,
                        imageUrl = market.imageUrl,
                        isActive = if (market.isActive) 1L else 0L,
                        isClosed = if (market.isClosed) 1L else 0L,
                        lastUpdated = now
                    )
                }
                Logger.d("getMarkets: Cached ${markets.size} markets to database")
                
                emit(Result.success(markets))
            },
            onFailure = { error ->
                Logger.e("getMarkets: API failed - ${error.message}", error)
                // If API fails but we have cache, don't emit error
                if (cached.isEmpty()) {
                    emit(Result.failure(error))
                }
            }
        )
    }
    
    suspend fun getMarketById(id: String): Result<Market> {
        // Try cache first
        val cached = queries.getMarketById(id).executeAsOneOrNull()
        if (cached != null) {
            return Result.success(cached.toDomain())
        }
        
        // Fetch from API
        return api.getMarketById(id).map { dto ->
            MarketMapper.fromDto(dto)
        }
    }
    
    suspend fun searchMarkets(query: String): List<Market> {
        return queries.searchMarkets(query, query).executeAsList().map { entity -> entity.toDomain() }
    }
    
    suspend fun getMarketsBySport(sport: String): List<Market> {
        return queries.getMarketsBySport(sport).executeAsList().map { entity -> entity.toDomain() }
    }
    
    suspend fun getTopMovers(limit: Int = 5): List<Market> {
        return queries.getTopMovers(limit.toLong()).executeAsList().map { entity -> entity.toDomain() }
    }
    
    private fun MarketEntity.toDomain(): Market {
        return Market(
            id = id,
            conditionId = conditionId,
            title = title,
            description = description,
            sport = sport,
            event = event,
            yesProb = yesProb.toInt(),
            noProb = noProb.toInt(),
            volume24h = volume24h,
            volumeNum = volumeNum,
            liquidity = liquidity,
            liquidityNum = liquidityNum,
            resolveDate = resolveDate,
            imageUrl = imageUrl,
            isActive = isActive == 1L,
            isClosed = isClosed == 1L
        )
    }
}
