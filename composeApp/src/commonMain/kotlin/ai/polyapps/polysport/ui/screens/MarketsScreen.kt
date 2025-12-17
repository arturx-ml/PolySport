package ai.polyapps.polysport.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.polyapps.polysport.domain.model.Market
import ai.polyapps.polysport.presentation.MarketsUiState
import ai.polyapps.polysport.ui.components.*
import ai.polyapps.polysport.ui.theme.*

@Composable
fun MarketsScreen(
    onNavigate: (NavItem) -> Unit,
    onMarketClick: (String) -> Unit,
    uiState: MarketsUiState = MarketsUiState(),
    onSearchChange: (String) -> Unit = {},
    onFilterChange: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val filters = listOf("All", "Politics", "Crypto", "Business", "AI", "Football", "UFC")
    
    val filteredMarkets = uiState.filteredMarkets.ifEmpty { uiState.markets }
    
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
                    text = "Markets",
                    color = TextPrimary,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Normal,
                    letterSpacing = (-0.5).sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Explore sports prediction markets",
                    color = TextSecondary,
                    fontSize = 13.sp
                )
            }
            
            // Search Bar
            SearchBar(
                value = uiState.searchQuery,
                onValueChange = onSearchChange,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Filter Chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filters) { filter ->
                    FilterChip(
                        text = filter,
                        isSelected = uiState.selectedFilter == filter,
                        onClick = { onFilterChange(filter) }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Markets List
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredMarkets) { market ->
                    MarketListItem(
                        market = market,
                        onClick = { onMarketClick(market.id) }
                    )
                }
            }
        }
        
        // Bottom Navigation
        BottomNav(
            activeItem = NavItem.MARKETS,
            onNavigate = onNavigate,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
