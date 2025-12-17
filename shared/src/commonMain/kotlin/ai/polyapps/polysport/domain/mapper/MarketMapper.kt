package ai.polyapps.polysport.domain.mapper

import ai.polyapps.polysport.data.api.dto.PolymarketEventDto
import ai.polyapps.polysport.data.api.dto.PolymarketMarketDto
import ai.polyapps.polysport.domain.model.Market

object MarketMapper {
    
    fun fromDto(dto: PolymarketMarketDto, eventTitle: String? = null): Market {
        // outcomePrices comes as JSON string like "[\"0.5\", \"0.5\"]"
        val pricesString = dto.outcomePrices
        val prices = parseOutcomePrices(pricesString)
        val yesPrice = prices.getOrNull(0) ?: 0.5
        val noPrice = prices.getOrNull(1) ?: (1 - yesPrice)
        
        // Categorize based on tags
        val category = dto.tags?.firstOrNull()?.label ?: detectCategory(dto.question ?: "")
        
        return Market(
            id = dto.id ?: dto.conditionId ?: "",
            conditionId = dto.conditionId,
            title = dto.question ?: "Unknown Market",
            description = dto.description,
            sport = category,
            event = eventTitle,
            yesProb = (yesPrice * 100).toInt(),
            noProb = (noPrice * 100).toInt(),
            volume24h = formatVolume(dto.volumeNum ?: 0.0),
            volumeNum = dto.volumeNum ?: 0.0,
            liquidity = formatVolume(dto.liquidityNum ?: 0.0),
            liquidityNum = dto.liquidityNum ?: 0.0,
            resolveDate = dto.endDateIso?.take(10) ?: dto.gameStartTime?.take(10),
            imageUrl = dto.image ?: dto.icon,
            isActive = dto.active ?: true,
            isClosed = dto.closed ?: false
        )
    }
    
    fun fromEvent(event: PolymarketEventDto): List<Market> {
        return event.markets?.map { marketDto ->
            fromDto(marketDto, event.title)
        } ?: emptyList()
    }
    
    private fun formatVolume(value: Double): String {
        return when {
            value >= 1_000_000 -> "$${String.format("%.1f", value / 1_000_000)}M"
            value >= 1_000 -> "$${String.format("%.1f", value / 1_000)}K"
            else -> "$${String.format("%.0f", value)}"
        }
    }
    
    private fun parseOutcomePrices(pricesString: String?): List<Double> {
        if (pricesString.isNullOrBlank()) return emptyList()
        return try {
            // Parse JSON array string like "[\"0.5\", \"0.5\"]"
            pricesString
                .trim()
                .removePrefix("[")
                .removeSuffix("]")
                .split(",")
                .map { it.trim().removeSurrounding("\"").toDoubleOrNull() ?: 0.0 }
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    private fun detectCategory(question: String): String {
        val q = question.lowercase()
        return when {
            q.contains("nfl") || q.contains("football") || q.contains("super bowl") -> "Football"
            q.contains("nba") || q.contains("basketball") -> "Basketball"
            q.contains("mlb") || q.contains("baseball") -> "Baseball"
            q.contains("ufc") || q.contains("mma") || q.contains("fight") -> "UFC"
            q.contains("soccer") || q.contains("premier league") || q.contains("world cup") -> "Soccer"
            q.contains("crypto") || q.contains("bitcoin") || q.contains("ethereum") -> "Crypto"
            q.contains("trump") || q.contains("biden") || q.contains("election") || q.contains("president") -> "Politics"
            q.contains("ceo") || q.contains("company") || q.contains("stock") -> "Business"
            q.contains("ai") || q.contains("gpt") || q.contains("openai") -> "AI"
            else -> "Markets"
        }
    }
}
