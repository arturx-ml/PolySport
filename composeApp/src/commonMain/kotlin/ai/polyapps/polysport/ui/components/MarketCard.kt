package ai.polyapps.polysport.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.polyapps.polysport.domain.model.Market
import kotlin.random.Random
import ai.polyapps.polysport.ui.theme.*

@Composable
fun MarketCard(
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
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(CardBackground)
            .border(1.dp, CardBorder, RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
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
                    // Sport label
                    Text(
                        text = market.sport.uppercase(),
                        color = Primary,
                        fontSize = 11.sp,
                        letterSpacing = 1.sp,
                        fontWeight = FontWeight.Medium
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    // Title
                    Text(
                        text = market.title,
                        color = TextPrimary,
                        fontSize = 15.sp,
                        lineHeight = 20.sp
                    )
                }
                
                // Chevron icon placeholder (using text for now)
                Text(
                    text = "›",
                    color = TextMuted,
                    fontSize = 24.sp,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Probability bar
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "YES ${market.yesProb}%",
                        color = Success,
                        fontSize = 12.sp
                    )
                    Text(
                        text = "NO ${market.noProb}%",
                        color = Error,
                        fontSize = 12.sp
                    )
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Probability bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(Background)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(market.yesProb.toFloat())
                            .fillMaxHeight()
                            .background(Success)
                    )
                    Box(
                        modifier = Modifier
                            .weight(market.noProb.toFloat())
                            .fillMaxHeight()
                            .background(Error)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Bottom row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "24h Vol: ${market.volume24h}",
                    color = TextMuted,
                    fontSize = 12.sp
                )
                
                // Sparkline
                MiniSparkline(
                    data = sparkline,
                    modifier = Modifier
                        .width(80.dp)
                        .height(32.dp)
                )
            }
        }
    }
}
