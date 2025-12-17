package ai.polyapps.polysport.domain.model

data class Market(
    val id: String,
    val conditionId: String?,
    val title: String,
    val description: String?,
    val sport: String,
    val event: String?,
    val yesProb: Int,
    val noProb: Int,
    val volume24h: String,
    val volumeNum: Double,
    val liquidity: String,
    val liquidityNum: Double,
    val resolveDate: String?,
    val imageUrl: String?,
    val isActive: Boolean,
    val isClosed: Boolean
)

data class MarketPricePoint(
    val timestamp: Long,
    val yesPrice: Double,
    val noPrice: Double
)

data class MarketStats(
    val totalMarkets: Int,
    val totalVolume: Double,
    val totalLiquidity: Double
)
