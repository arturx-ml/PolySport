package ai.polyapps.polysport.data.model

data class Bet(
    val id: String,
    val marketTitle: String,
    val outcome: BetOutcome,
    val entryProb: Int,
    val currentProb: Int,
    val amount: String,
    val pnl: Double
)

enum class BetOutcome {
    YES, NO
}
