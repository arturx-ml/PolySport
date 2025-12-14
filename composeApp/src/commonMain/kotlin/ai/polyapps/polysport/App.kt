package ai.polyapps.polysport

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import org.jetbrains.compose.ui.tooling.preview.Preview
import ai.polyapps.polysport.ui.screens.EntryScreen
import ai.polyapps.polysport.ui.theme.PolyStatsTheme

@Composable
@Preview
fun App() {
    PolyStatsTheme {
        var currentScreen by remember { mutableStateOf("entry") }
        
        when (currentScreen) {
            "entry" -> EntryScreen(
                onEnterDashboard = { currentScreen = "dashboard" },
                onMarketClick = { marketId -> 
                    // TODO: Navigate to market details
                }
            )
            "dashboard" -> {
                // TODO: Dashboard screen
            }
        }
    }
}