package ai.polyapps.polysport.data

import ai.polyapps.polysport.data.model.Market
import kotlin.random.Random

private fun generateSparkline(): List<Float> {
    var value = 50f
    return List(20) {
        value += (Random.nextFloat() - 0.5f) * 10f
        value = value.coerceIn(20f, 80f)
        value
    }
}

val mockMarkets = listOf(
    Market(
        id = "1",
        title = "Will Arsenal finish in Premier League Top 4?",
        event = "Premier League 2024/25",
        sport = "Football",
        yesProb = 68,
        noProb = 32,
        volume24h = "$1.2M",
        sparkline = generateSparkline(),
        resolveDate = "May 25, 2025",
        liquidity = "$2.8M"
    ),
    Market(
        id = "2",
        title = "Will Conor McGregor defeat Michael Chandler?",
        event = "UFC 303",
        sport = "UFC",
        yesProb = 72,
        noProb = 28,
        volume24h = "$890K",
        sparkline = generateSparkline(),
        resolveDate = "Jun 29, 2025",
        liquidity = "$1.9M"
    ),
    Market(
        id = "3",
        title = "Will Lakers make NBA Playoffs 2025?",
        event = "NBA Season 2024-25",
        sport = "Basketball",
        yesProb = 54,
        noProb = 46,
        volume24h = "$760K",
        sparkline = generateSparkline(),
        resolveDate = "Apr 13, 2025",
        liquidity = "$1.5M"
    ),
    Market(
        id = "4",
        title = "Will Manchester City win Champions League?",
        event = "UCL 2024/25",
        sport = "Football",
        yesProb = 61,
        noProb = 39,
        volume24h = "$1.5M",
        sparkline = generateSparkline(),
        resolveDate = "May 31, 2025",
        liquidity = "$3.2M"
    ),
    Market(
        id = "5",
        title = "Will Islam Makhachev defend title vs Arman?",
        event = "UFC 305",
        sport = "UFC",
        yesProb = 79,
        noProb = 21,
        volume24h = "$620K",
        sparkline = generateSparkline(),
        resolveDate = "Aug 17, 2025",
        liquidity = "$1.4M"
    )
)
