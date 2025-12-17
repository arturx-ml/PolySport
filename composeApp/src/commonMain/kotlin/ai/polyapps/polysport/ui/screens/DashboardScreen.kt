package ai.polyapps.polysport.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.polyapps.polysport.domain.model.Market
import ai.polyapps.polysport.presentation.MarketsUiState
import ai.polyapps.polysport.ui.components.BottomNav
import ai.polyapps.polysport.ui.components.NavItem
import ai.polyapps.polysport.ui.components.TopMoverCard
import ai.polyapps.polysport.ui.theme.*

@Composable
fun DashboardScreen(
    onNavigate: (NavItem) -> Unit,
    onMarketClick: (String) -> Unit,
    uiState: MarketsUiState = MarketsUiState(),
    modifier: Modifier = Modifier
) {
    val topMovers = uiState.topMovers.ifEmpty { uiState.markets.take(4) }
    val marketsCount = uiState.markets.size
    val trendingSports = listOf(
        Triple("Football", "⚽", 0),
        Triple("UFC", "🥊", 1),
        Triple("Basketball", "🏀", 2)
    )
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .padding(top = 64.dp, bottom = 24.dp)
                    .statusBarsPadding()
            ) {
                Text(
                    text = "Dashboard",
                    color = TextPrimary,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Normal,
                    letterSpacing = (-0.5).sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Market intelligence overview",
                    color = TextSecondary,
                    fontSize = 13.sp
                )
            }
            
            // Summary Card
            Box(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(CardBackground)
                    .border(1.dp, CardBorder, RoundedCornerShape(20.dp))
                    .padding(24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Markets
                    Column {
                        Text(
                            text = "MARKETS",
                            color = TextMuted,
                            fontSize = 11.sp,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "$marketsCount",
                            color = TextPrimary,
                            fontSize = 24.sp
                        )
                    }
                    
                    // Exposure
                    Column {
                        Text(
                            text = "EXPOSURE",
                            color = TextMuted,
                            fontSize = 11.sp,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "$2.5K",
                            color = TextPrimary,
                            fontSize = 24.sp
                        )
                    }
                    
                    // PnL
                    Column {
                        Text(
                            text = "PNL",
                            color = TextMuted,
                            fontSize = 11.sp,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "+$847",
                                color = Success,
                                fontSize = 24.sp
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "↗",
                                color = Success,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Top Movers Section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "TOP MOVERS",
                    color = TextMuted,
                    fontSize = 13.sp,
                    letterSpacing = 1.2.sp,
                    fontWeight = FontWeight.Medium
                )
                Row(
                    modifier = Modifier.clickable { onNavigate(NavItem.MARKETS) },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "See all",
                        color = Primary,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "↗",
                        color = Primary,
                        fontSize = 12.sp
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Top Movers Horizontal List
            LazyRow(
                contentPadding = PaddingValues(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(topMovers) { market ->
                    TopMoverCard(
                        market = market,
                        onClick = { onMarketClick(market.id) }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Trending Sports Section
            Text(
                text = "TRENDING SPORTS",
                color = TextMuted,
                fontSize = 13.sp,
                letterSpacing = 1.2.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Trending Sports Grid
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                trendingSports.forEach { (sport, emoji, _) ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(16.dp))
                            .background(CardBackground)
                            .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
                            .clickable { onNavigate(NavItem.MARKETS) }
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(Background),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = emoji,
                                    fontSize = 18.sp
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = sport,
                                color = TextPrimary,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        // Bottom Navigation
        BottomNav(
            activeItem = NavItem.DASHBOARD,
            onNavigate = onNavigate,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
