package ai.polyapps.polysport.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.polyapps.polysport.domain.model.Market
import ai.polyapps.polysport.ui.theme.*

@Composable
fun MarketListItem(
    market: Market,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(CardBackground)
            .border(1.dp, CardBorder, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .padding(20.dp)
    ) {
        Column {
            // Header
            Column(modifier = Modifier.fillMaxWidth()) {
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
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Resolves ${market.resolveDate ?: "TBD"}",
                    color = TextMuted,
                    fontSize = 11.sp
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Probability boxes
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // YES box
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Background)
                        .padding(12.dp)
                ) {
                    Column {
                        Text(
                            text = "YES",
                            color = Success,
                            fontSize = 10.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${market.yesProb}%",
                            color = TextPrimary,
                            fontSize = 20.sp
                        )
                    }
                }
                
                // NO box
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Background)
                        .padding(12.dp)
                ) {
                    Column {
                        Text(
                            text = "NO",
                            color = Error,
                            fontSize = 10.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${market.noProb}%",
                            color = TextPrimary,
                            fontSize = 20.sp
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Volume and Liquidity
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Volume: ${market.volume24h}",
                    color = TextMuted,
                    fontSize = 11.sp
                )
                Text(
                    text = "Liquidity: ${market.liquidity}",
                    color = TextMuted,
                    fontSize = 11.sp
                )
            }
        }
    }
}
