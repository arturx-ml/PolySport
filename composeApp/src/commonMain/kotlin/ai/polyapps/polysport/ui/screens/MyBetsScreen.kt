package ai.polyapps.polysport.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.polyapps.polysport.data.mockBets
import ai.polyapps.polysport.ui.components.BetCard
import ai.polyapps.polysport.ui.components.BottomNav
import ai.polyapps.polysport.ui.components.NavItem
import ai.polyapps.polysport.ui.theme.*
import kotlin.math.abs

@Composable
fun MyBetsScreen(
    onNavigate: (NavItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val totalPnL = mockBets.sumOf { it.pnl }
    val winningBets = mockBets.count { it.pnl > 0 }
    val winRate = (winningBets.toDouble() / mockBets.size * 100).toInt()
    val isProfit = totalPnL >= 0
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp)
        ) {
            // Header
            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .padding(top = 64.dp, bottom = 24.dp)
                    .statusBarsPadding()
            ) {
                Text(
                    text = "My Bets",
                    color = TextPrimary,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Normal,
                    letterSpacing = (-0.5).sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Active positions",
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
                    // Total P&L
                    Column {
                        Text(
                            text = "TOTAL P&L",
                            color = TextMuted,
                            fontSize = 11.sp,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "$${String.format("%.2f", abs(totalPnL))}",
                                color = if (isProfit) Success else Error,
                                fontSize = 28.sp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isProfit) "↗" else "↘",
                                color = if (isProfit) Success else Error,
                                fontSize = 20.sp
                            )
                        }
                    }
                    
                    // Win Rate
                    Column {
                        Text(
                            text = "WIN RATE",
                            color = TextMuted,
                            fontSize = 11.sp,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "$winRate%",
                            color = TextPrimary,
                            fontSize = 28.sp
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Active Positions header
            Text(
                text = "ACTIVE POSITIONS (${mockBets.size})",
                color = TextMuted,
                fontSize = 13.sp,
                letterSpacing = 1.2.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
            )
            
            // Bets List
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(mockBets) { bet ->
                    BetCard(bet = bet)
                }
                
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
        
        // Bottom Navigation
        BottomNav(
            activeItem = NavItem.MY_BETS,
            onNavigate = onNavigate,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
