package ai.polyapps.polysport.data.api

import ai.polyapps.polysport.data.api.dto.PolymarketEventDto
import ai.polyapps.polysport.data.api.dto.PolymarketMarketDto
import ai.polyapps.polysport.util.Logger
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*

class PolymarketApi(private val client: HttpClient) {
    
    suspend fun getEvents(
        tag: String? = null,
        limit: Int = 50,
        offset: Int = 0
    ): Result<List<PolymarketEventDto>> {
        val url = "${ApiConfig.POLYMARKET_BASE_URL}/events"
        Logger.d("getEvents: Fetching from $url (limit=$limit, offset=$offset, tag=$tag)")
        return try {
            val response = client.get(url) {
                parameter("limit", limit)
                parameter("offset", offset)
                parameter("active", true)
                parameter("closed", false)
                tag?.let { parameter("tag", it) }
            }
            // API returns direct array, not wrapped
            val events = response.body<List<PolymarketEventDto>>()
            Logger.d("getEvents: Success - received ${events.size} events")
            Result.success(events)
        } catch (e: Exception) {
            Logger.e("getEvents: Failed - ${e.message}", e)
            Result.failure(e)
        }
    }
    
    suspend fun getSportsEvents(limit: Int = 50): Result<List<PolymarketEventDto>> {
        // Polymarket doesn't have a reliable sports tag filter currently
        // Fetch all active events - the app can filter/categorize client-side
        return getEvents(tag = null, limit = limit)
    }
    
    suspend fun getMarkets(
        limit: Int = 50,
        offset: Int = 0
    ): Result<List<PolymarketMarketDto>> {
        val url = "${ApiConfig.POLYMARKET_BASE_URL}/markets"
        Logger.d("getMarkets: Fetching from $url (limit=$limit, offset=$offset)")
        return try {
            val response = client.get(url) {
                parameter("limit", limit)
                parameter("offset", offset)
                parameter("active", true)
                parameter("closed", false)
            }
            // API returns direct array
            val markets = response.body<List<PolymarketMarketDto>>()
            Logger.d("getMarkets: Success - received ${markets.size} markets")
            Result.success(markets)
        } catch (e: Exception) {
            Logger.e("getMarkets: Failed - ${e.message}", e)
            Result.failure(e)
        }
    }
    
    suspend fun getMarketById(marketId: String): Result<PolymarketMarketDto> {
        Logger.d("getMarketById: Fetching market $marketId")
        return try {
            val response = client.get("${ApiConfig.POLYMARKET_BASE_URL}/markets/$marketId")
            val market = response.body<PolymarketMarketDto>()
            Logger.d("getMarketById: Success - ${market.question?.take(50)}")
            Result.success(market)
        } catch (e: Exception) {
            Logger.e("getMarketById: Failed - ${e.message}", e)
            Result.failure(e)
        }
    }
    
    suspend fun getEventById(eventId: String): Result<PolymarketEventDto> {
        Logger.d("getEventById: Fetching event $eventId")
        return try {
            val response = client.get("${ApiConfig.POLYMARKET_BASE_URL}/events/$eventId")
            val event = response.body<PolymarketEventDto>()
            Logger.d("getEventById: Success - ${event.title?.take(50)}")
            Result.success(event)
        } catch (e: Exception) {
            Logger.e("getEventById: Failed - ${e.message}", e)
            Result.failure(e)
        }
    }
}
