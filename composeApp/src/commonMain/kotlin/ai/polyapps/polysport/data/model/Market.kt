package ai.polyapps.polysport.data.model

data class Market(
    val id: String,
    val title: String,
    val event: String,
    val sport: String,
    val yesProb: Int,
    val noProb: Int,
    val volume24h: String,
    val sparkline: List<Float>,
    val resolveDate: String,
    val liquidity: String
)
