package ai.polyapps.polysport.data

import ai.polyapps.polysport.data.model.Bet
import ai.polyapps.polysport.data.model.BetOutcome

val mockBets = listOf(
    Bet(
        id = "b1",
        marketTitle = "Will Arsenal finish in Premier League Top 4?",
        outcome = BetOutcome.YES,
        entryProb = 62,
        currentProb = 68,
        amount = "$500",
        pnl = 48.39
    ),
    Bet(
        id = "b2",
        marketTitle = "Will Conor McGregor defeat Michael Chandler?",
        outcome = BetOutcome.YES,
        entryProb = 75,
        currentProb = 72,
        amount = "$300",
        pnl = -12.00
    ),
    Bet(
        id = "b3",
        marketTitle = "Will Lakers make NBA Playoffs 2025?",
        outcome = BetOutcome.NO,
        entryProb = 48,
        currentProb = 46,
        amount = "$400",
        pnl = 17.39
    ),
    Bet(
        id = "b4",
        marketTitle = "Will Manchester City win Champions League?",
        outcome = BetOutcome.YES,
        entryProb = 58,
        currentProb = 61,
        amount = "$750",
        pnl = 38.79
    ),
    Bet(
        id = "b5",
        marketTitle = "Will Celtics win over 50 games this season?",
        outcome = BetOutcome.YES,
        entryProb = 80,
        currentProb = 83,
        amount = "$600",
        pnl = 22.50
    )
)
