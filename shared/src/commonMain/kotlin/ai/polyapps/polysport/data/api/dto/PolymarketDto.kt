package ai.polyapps.polysport.data.api.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PolymarketMarketsResponse(
    val markets: List<PolymarketMarketDto>? = null,
    val data: List<PolymarketMarketDto>? = null
)

@Serializable
data class PolymarketMarketDto(
    val id: String? = null,
    @SerialName("condition_id")
    val conditionId: String? = null,
    val slug: String? = null,
    val question: String? = null,
    val description: String? = null,
    @SerialName("end_date_iso")
    val endDateIso: String? = null,
    @SerialName("game_start_time")
    val gameStartTime: String? = null,
    val active: Boolean? = null,
    val closed: Boolean? = null,
    val archived: Boolean? = null,
    val volume: String? = null,
    @SerialName("volume_num")
    val volumeNum: Double? = null,
    val liquidity: String? = null,
    @SerialName("liquidity_num")
    val liquidityNum: Double? = null,
    @SerialName("outcomes")
    val outcomes: String? = null,
    @SerialName("outcomePrices")
    val outcomePrices: String? = null,
    @SerialName("best_bid")
    val bestBid: Double? = null,
    @SerialName("best_ask")
    val bestAsk: Double? = null,
    @SerialName("last_trade_price")
    val lastTradePrice: Double? = null,
    val tags: List<PolymarketTagDto>? = null,
    val image: String? = null,
    val icon: String? = null
)

@Serializable
data class PolymarketTagDto(
    val id: String? = null,
    val label: String? = null,
    val slug: String? = null
)

@Serializable
data class PolymarketEventDto(
    val id: String? = null,
    val slug: String? = null,
    val title: String? = null,
    val description: String? = null,
    @SerialName("end_date")
    val endDate: String? = null,
    val markets: List<PolymarketMarketDto>? = null,
    val volume: Double? = null,
    val liquidity: Double? = null,
    val tags: List<PolymarketTagDto>? = null
)

@Serializable
data class PolymarketEventsResponse(
    val data: List<PolymarketEventDto>? = null
)

@Serializable
data class PolymarketPriceHistoryResponse(
    val history: List<PolymarketPricePointDto>? = null
)

@Serializable
data class PolymarketPricePointDto(
    @SerialName("t")
    val timestamp: Long? = null,
    @SerialName("p")
    val price: Double? = null
)
