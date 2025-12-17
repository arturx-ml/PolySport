package ai.polyapps.polysport.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.polyapps.polysport.data.model.Bet
import ai.polyapps.polysport.data.model.BetOutcome
import ai.polyapps.polysport.ui.theme.*
import kotlin.math.abs

@Composable
fun BetCard(
    bet: Bet,
    modifier: Modifier = Modifier
) {
    val pnlPercent = ((bet.currentProb - bet.entryProb).toDouble() / bet.entryProb) * 100
    val isProfit = bet.pnl >= 0
    val pnlColor = if (isProfit) Success else Error
    val outcomeColor = if (bet.outcome == BetOutcome.YES) Success else Error
    
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(CardBackground)
            .border(1.dp, CardBorder, RoundedCornerShape(18.dp))
            .padding(20.dp)
    ) {
        Column {
            // Header row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = bet.outcome.name,
                        color = outcomeColor,
                        fontSize = 10.sp,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = bet.marketTitle,
                        color = TextPrimary,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                }
                
                // PnL value
                Text(
                    text = "${if (isProfit) "+" else ""}${String.format("%.2f", bet.pnl)}",
                    color = pnlColor,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(start = 12.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Entry/Current boxes
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Entry box
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Background)
                        .padding(12.dp)
                ) {
                    Column {
                        Text(
                            text = "Entry",
                            color = TextMuted,
                            fontSize = 10.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${bet.entryProb}%",
                            color = TextPrimary,
                            fontSize = 18.sp
                        )
                    }
                }
                
                // Current box
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Background)
                        .padding(12.dp)
                ) {
                    Column {
                        Text(
                            text = "Current",
                            color = TextMuted,
                            fontSize = 10.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${bet.currentProb}%",
                            color = TextPrimary,
                            fontSize = 18.sp
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Progress bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(Background)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(fraction = (abs(pnlPercent) / 100.0).coerceIn(0.0, 1.0).toFloat())
                        .background(pnlColor)
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Footer
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Amount: ${bet.amount}",
                    color = TextMuted,
                    fontSize = 11.sp
                )
                Text(
                    text = "${if (pnlPercent >= 0) "+" else ""}${String.format("%.1f", pnlPercent)}%",
                    color = pnlColor,
                    fontSize = 11.sp
                )
            }
        }
    }
}
