package ai.polyapps.polysport.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.polyapps.polysport.domain.model.Market
import ai.polyapps.polysport.ui.theme.*
import kotlin.random.Random

@Composable
fun TopMoverCard(
    market: Market,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Generate mock sparkline based on market id hash
    val sparkline = remember(market.id) {
        val seed = market.id.hashCode()
        val random = Random(seed)
        List(10) { random.nextFloat() * 0.3f + 0.35f }
    }
    Box(
        modifier = modifier
            .width(280.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(CardBackground)
            .border(1.dp, CardBorder, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Column {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = market.sport.uppercase(),
                        color = Primary,
                        fontSize = 10.sp,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = market.title,
                        color = TextPrimary,
                        fontSize = 13.sp,
                        lineHeight = 18.sp,
                        maxLines = 2
                    )
                }
                
                // Trend indicator
                Text(
                    text = if (market.yesProb > 60) "↗" else "↘",
                    color = if (market.yesProb > 60) Success else Error,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Probability and sparkline
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${market.yesProb}%",
                    color = TextPrimary,
                    fontSize = 20.sp
                )
                
                MiniSparkline(
                    data = sparkline,
                    modifier = Modifier
                        .width(64.dp)
                        .height(24.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Vol: ${market.volume24h}",
                color = TextMuted,
                fontSize = 11.sp
            )
        }
    }
}
