package ai.polyapps.polysport.data

data class Stats(
    val trackedMarkets: Int,
    val exposure: String,
    val pnl: String
)

val mockStats = Stats(
    trackedMarkets = 24,
    exposure = "$2.6K",
    pnl = "+$114.07"
)
