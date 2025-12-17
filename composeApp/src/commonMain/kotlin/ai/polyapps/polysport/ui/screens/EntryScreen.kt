package ai.polyapps.polysport.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.polyapps.polysport.domain.model.Market
import ai.polyapps.polysport.presentation.MarketsUiState
import ai.polyapps.polysport.ui.components.MarketCard
import ai.polyapps.polysport.ui.theme.*

@Composable
fun EntryScreen(
    onEnterDashboard: () -> Unit,
    onMarketClick: (String) -> Unit,
    uiState: MarketsUiState = MarketsUiState(),
    modifier: Modifier = Modifier
) {
    val topMarkets = uiState.markets.take(3)
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 24.dp)
            .statusBarsPadding()
    ) {
        // Header
        Column(
            modifier = Modifier
                .padding(top = 64.dp, bottom = 48.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                // Logo icon
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    Primary.copy(alpha = 0.2f),
                                    Primary.copy(alpha = 0.1f)
                                )
                            )
                        )
                        .border(
                            width = 1.dp,
                            color = Primary.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "↗",
                        color = Primary,
                        fontSize = 24.sp
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                // App name
                Text(
                    text = buildAnnotatedString {
                        append("Poly")
                        withStyle(style = SpanStyle(color = Primary)) {
                            append("Stats")
                        }
                    },
                    color = TextPrimary,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Normal,
                    letterSpacing = (-0.5).sp
                )
            }
            
            // Tagline
            Text(
                text = "Smart Sports Prediction Insights",
                color = TextSecondary,
                fontSize = 15.sp,
                letterSpacing = 0.5.sp,
                modifier = Modifier.padding(start = 60.dp)
            )
        }
        
        // Active Markets section
        Text(
            text = "ACTIVE MARKETS",
            color = TextMuted,
            fontSize = 13.sp,
            letterSpacing = 1.2.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        // Markets list
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(topMarkets) { market ->
                MarketCard(
                    market = market,
                    onClick = { onMarketClick(market.id) }
                )
            }
        }
        
        // CTA Button
        Button(
            onClick = onEnterDashboard,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp)
                .height(56.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Primary,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Open Dashboard",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
