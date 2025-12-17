package ai.polyapps.polysport.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.polyapps.polysport.ui.theme.*

enum class NavItem(val label: String, val icon: String) {
    DASHBOARD("Overview", "⊞"),
    MARKETS("Markets", "📈"),
    MY_BETS("My Bets", "◎"),
    SETTINGS("Settings", "⚙")
}

@Composable
fun BottomNav(
    activeItem: NavItem,
    onNavigate: (NavItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(CardBackground.copy(alpha = 0.95f))
            .height(80.dp)
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavItem.entries.forEach { item ->
            val isActive = item == activeItem
            val color = if (isActive) Primary else TextMuted
            
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onNavigate(item) }
                    .padding(vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = item.icon,
                    fontSize = 20.sp,
                    color = color
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.label,
                    fontSize = 10.sp,
                    color = color
                )
            }
        }
    }
}
