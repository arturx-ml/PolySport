package ai.polyapps.polysport.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.polyapps.polysport.data.mockMarkets
import ai.polyapps.polysport.ui.components.PriceChart
import ai.polyapps.polysport.ui.components.PricePoint
import ai.polyapps.polysport.ui.components.VolumeChart
import ai.polyapps.polysport.ui.components.VolumePoint
import ai.polyapps.polysport.ui.theme.*
import kotlin.random.Random

private enum class Tab { OVERVIEW, PRICE, LIQUIDITY }
private enum class TimeRange { SEVEN_DAYS, THIRTY_DAYS }

@Composable
fun MarketDetailsScreen(
    marketId: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val market = mockMarkets.find { it.id == marketId } ?: mockMarkets.first()
    
    var activeTab by remember { mutableStateOf(Tab.OVERVIEW) }
    var timeRange by remember { mutableStateOf(TimeRange.SEVEN_DAYS) }
    
    // Generate mock price history
    val priceHistory = remember {
        var currentYes = market.yesProb + (Random.nextFloat() - 0.5f) * 20
        List(30) { i ->
            currentYes += (Random.nextFloat() - 0.5f) * 5
            currentYes = currentYes.coerceIn(20f, 80f)
            val yes = currentYes.toInt()
            PricePoint(
                date = "Day ${30 - i}",
                yes = yes,
                no = 100 - yes
            )
        }
    }
    
    // Generate mock volume history
    val volumeHistory = remember {
        List(14) { i ->
            VolumePoint(
                date = "Day ${14 - i}",
                volume = Random.nextLong(100000, 600000)
            )
        }
    }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .padding(top = 64.dp, bottom = 24.dp)
                .statusBarsPadding()
        ) {
            // Back button
            Row(
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(bottom = 24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "←",
                    color = TextSecondary,
                    fontSize = 20.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Back",
                    color = TextSecondary,
                    fontSize = 14.sp
                )
            }
            
            // Sport label
            Text(
                text = market.sport.uppercase(),
                color = Primary,
                fontSize = 10.sp,
                letterSpacing = 1.sp
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Title
            Text(
                text = market.title,
                color = TextPrimary,
                fontSize = 24.sp,
                lineHeight = 32.sp
            )
        }
        
        // Probability Card
        Box(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(CardBackground)
                .border(1.dp, CardBorder, RoundedCornerShape(20.dp))
                .padding(24.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // YES
                    Column {
                        Text(
                            text = "YES",
                            color = Success,
                            fontSize = 11.sp,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${market.yesProb}%",
                            color = TextPrimary,
                            fontSize = 36.sp
                        )
                        Text(
                            text = "Implied probability",
                            color = TextMuted,
                            fontSize = 12.sp
                        )
                    }
                    
                    // NO
                    Column {
                        Text(
                            text = "NO",
                            color = Error,
                            fontSize = 11.sp,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${market.noProb}%",
                            color = TextPrimary,
                            fontSize = 36.sp
                        )
                        Text(
                            text = "Implied probability",
                            color = TextMuted,
                            fontSize = 12.sp
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Probability bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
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
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Stats Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Volume
            StatCard(
                icon = "📊",
                label = "Volume",
                value = market.volume24h,
                modifier = Modifier.weight(1f)
            )
            
            // Liquidity
            StatCard(
                icon = "💧",
                label = "Liquidity",
                value = market.liquidity,
                modifier = Modifier.weight(1f)
            )
            
            // 24h Change
            StatCard(
                icon = "↗",
                iconColor = Success,
                label = "24h Change",
                value = "+${Random.nextInt(2, 12)}%",
                valueColor = Success,
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TabButton(
                text = "Overview",
                isSelected = activeTab == Tab.OVERVIEW,
                onClick = { activeTab = Tab.OVERVIEW },
                modifier = Modifier.weight(1f)
            )
            TabButton(
                text = "Price",
                isSelected = activeTab == Tab.PRICE,
                onClick = { activeTab = Tab.PRICE },
                modifier = Modifier.weight(1f)
            )
            TabButton(
                text = "Liquidity",
                isSelected = activeTab == Tab.LIQUIDITY,
                onClick = { activeTab = Tab.LIQUIDITY },
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Tab Content
        when (activeTab) {
            Tab.OVERVIEW -> OverviewTab(market, volumeHistory)
            Tab.PRICE -> PriceTab(priceHistory, timeRange) { timeRange = it }
            Tab.LIQUIDITY -> LiquidityTab(market)
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun StatCard(
    icon: String,
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    iconColor: Color = Primary,
    valueColor: Color = TextPrimary
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(CardBackground)
            .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Column {
            Text(
                text = icon,
                color = iconColor,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = label,
                color = TextMuted,
                fontSize = 11.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                color = valueColor,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun TabButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(40.dp)
            .clip(RoundedCornerShape(12.dp))
            .then(
                if (isSelected) {
                    Modifier.background(Primary)
                } else {
                    Modifier
                        .background(CardBackground)
                        .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                }
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else TextSecondary,
            fontSize = 13.sp
        )
    }
}

@Composable
private fun OverviewTab(
    market: ai.polyapps.polysport.data.model.Market,
    volumeHistory: List<VolumePoint>
) {
    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        // Market Information
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(CardBackground)
                .border(1.dp, CardBorder, RoundedCornerShape(20.dp))
                .padding(20.dp)
        ) {
            Column {
                Text(
                    text = "Market Information",
                    color = TextPrimary,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                InfoRow(label = "Resolves", value = market.resolveDate)
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    thickness = 1.dp,
                    color = CardBorder
                )
                InfoRow(label = "Event", value = market.event)
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    thickness = 1.dp,
                    color = CardBorder
                )
                InfoRow(label = "Data Source", value = "Polymarket")
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // Volume Trend
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(CardBackground)
                .border(1.dp, CardBorder, RoundedCornerShape(20.dp))
                .padding(20.dp)
        ) {
            Column {
                Text(
                    text = "Volume Trend",
                    color = TextPrimary,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                VolumeChart(data = volumeHistory)
            }
        }
    }
}

@Composable
private fun PriceTab(
    priceHistory: List<PricePoint>,
    timeRange: TimeRange,
    onTimeRangeChange: (TimeRange) -> Unit
) {
    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(CardBackground)
                .border(1.dp, CardBorder, RoundedCornerShape(20.dp))
                .padding(20.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Price History",
                        color = TextPrimary,
                        fontSize = 13.sp
                    )
                    
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TimeRangeButton(
                            text = "7d",
                            isSelected = timeRange == TimeRange.SEVEN_DAYS,
                            onClick = { onTimeRangeChange(TimeRange.SEVEN_DAYS) }
                        )
                        TimeRangeButton(
                            text = "30d",
                            isSelected = timeRange == TimeRange.THIRTY_DAYS,
                            onClick = { onTimeRangeChange(TimeRange.THIRTY_DAYS) }
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                val displayData = if (timeRange == TimeRange.SEVEN_DAYS) {
                    priceHistory.takeLast(7)
                } else {
                    priceHistory
                }
                
                PriceChart(data = displayData)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Legend
                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Success)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "YES",
                            color = TextMuted,
                            fontSize = 11.sp
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Error)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "NO",
                            color = TextMuted,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TimeRangeButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(if (isSelected) Primary else Background)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else TextSecondary,
            fontSize = 11.sp
        )
    }
}

@Composable
private fun LiquidityTab(market: ai.polyapps.polysport.data.model.Market) {
    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(CardBackground)
                .border(1.dp, CardBorder, RoundedCornerShape(20.dp))
                .padding(20.dp)
        ) {
            Column {
                Text(
                    text = "Liquidity Analysis",
                    color = TextPrimary,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                // Total Liquidity
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Total Liquidity",
                        color = TextMuted,
                        fontSize = 12.sp
                    )
                    Text(
                        text = market.liquidity,
                        color = TextPrimary,
                        fontSize = 12.sp
                    )
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Liquidity bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(Background)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(0.78f)
                            .background(Primary)
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                HorizontalDivider(thickness = 1.dp, color = CardBorder)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Market depth indicates strong liquidity with minimal slippage expected for standard order sizes.",
                    color = TextSecondary,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            color = TextMuted,
            fontSize = 12.sp
        )
        Text(
            text = value,
            color = TextPrimary,
            fontSize = 12.sp
        )
    }
}
