package ai.polyapps.polysport

import androidx.compose.runtime.*
import org.jetbrains.compose.ui.tooling.preview.Preview
import ai.polyapps.polysport.presentation.MarketsUiState
import ai.polyapps.polysport.presentation.MarketsViewModel
import ai.polyapps.polysport.ui.components.NavItem
import ai.polyapps.polysport.ui.getMarketsViewModel
import ai.polyapps.polysport.ui.screens.DashboardScreen
import ai.polyapps.polysport.ui.screens.EntryScreen
import ai.polyapps.polysport.ui.screens.MarketsScreen
import ai.polyapps.polysport.ui.screens.MyBetsScreen
import ai.polyapps.polysport.ui.screens.MarketDetailsScreen
import ai.polyapps.polysport.ui.screens.SettingsScreen
import ai.polyapps.polysport.ui.theme.PolyStatsTheme

@Composable
@Preview
fun App() {
    val viewModel = remember { getMarketsViewModel() }
    val uiState by viewModel.uiState.collectAsState()
    
    PolyStatsTheme {
        var currentScreen by remember { mutableStateOf("entry") }
        var selectedMarketId by remember { mutableStateOf<String?>(null) }
        var previousScreen by remember { mutableStateOf("dashboard") }
        
        when (currentScreen) {
            "entry" -> EntryScreen(
                onEnterDashboard = { currentScreen = "dashboard" },
                onMarketClick = { marketId -> 
                    selectedMarketId = marketId
                    previousScreen = "entry"
                    currentScreen = "market-details"
                },
                uiState = uiState
            )
            "dashboard" -> DashboardScreen(
                onNavigate = { navItem ->
                    currentScreen = when (navItem) {
                        NavItem.DASHBOARD -> "dashboard"
                        NavItem.MARKETS -> "markets"
                        NavItem.MY_BETS -> "my-bets"
                        NavItem.SETTINGS -> "settings"
                    }
                },
                onMarketClick = { marketId ->
                    selectedMarketId = marketId
                    previousScreen = "dashboard"
                    currentScreen = "market-details"
                },
                uiState = uiState
            )
            "markets" -> MarketsScreen(
                onNavigate = { navItem ->
                    currentScreen = when (navItem) {
                        NavItem.DASHBOARD -> "dashboard"
                        NavItem.MARKETS -> "markets"
                        NavItem.MY_BETS -> "my-bets"
                        NavItem.SETTINGS -> "settings"
                    }
                },
                onMarketClick = { marketId ->
                    selectedMarketId = marketId
                    previousScreen = "markets"
                    currentScreen = "market-details"
                },
                uiState = uiState,
                onSearchChange = { viewModel.onSearchQueryChange(it) },
                onFilterChange = { viewModel.onFilterChange(it) }
            )
            "my-bets" -> MyBetsScreen(
                onNavigate = { navItem ->
                    currentScreen = when (navItem) {
                        NavItem.DASHBOARD -> "dashboard"
                        NavItem.MARKETS -> "markets"
                        NavItem.MY_BETS -> "my-bets"
                        NavItem.SETTINGS -> "settings"
                    }
                }
            )
            "settings" -> SettingsScreen(
                onNavigate = { navItem ->
                    currentScreen = when (navItem) {
                        NavItem.DASHBOARD -> "dashboard"
                        NavItem.MARKETS -> "markets"
                        NavItem.MY_BETS -> "my-bets"
                        NavItem.SETTINGS -> "settings"
                    }
                }
            )
            "market-details" -> MarketDetailsScreen(
                marketId = selectedMarketId ?: "1",
                onBack = { currentScreen = previousScreen }
            )
        }
    }
}