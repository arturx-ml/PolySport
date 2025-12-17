package ai.polyapps.polysport.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.polyapps.polysport.ui.components.BottomNav
import ai.polyapps.polysport.ui.components.NavItem
import ai.polyapps.polysport.ui.components.SettingsItem
import ai.polyapps.polysport.ui.theme.*

@Composable
fun SettingsScreen(
    onNavigate: (NavItem) -> Unit,
    modifier: Modifier = Modifier
) {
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
                    text = "Settings",
                    color = TextPrimary,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Normal,
                    letterSpacing = (-0.5).sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Preferences and configuration",
                    color = TextSecondary,
                    fontSize = 13.sp
                )
            }
            
            // Appearance Section
            SettingsSection(title = "APPEARANCE") {
                SettingsItem(
                    icon = "🌙",
                    label = "Theme",
                    value = "Dark only",
                    enabled = false
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Preferences Section
            SettingsSection(title = "PREFERENCES") {
                SettingsItem(
                    icon = "🔔",
                    label = "Notifications",
                    value = "Enabled"
                )
                SettingsDivider()
                SettingsItem(
                    icon = "💵",
                    label = "Currency",
                    value = "USD"
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Data Section
            SettingsSection(title = "DATA") {
                SettingsItem(
                    icon = "🗄",
                    label = "Data Providers"
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // About Section
            SettingsSection(title = "ABOUT") {
                SettingsItem(
                    icon = "ℹ️",
                    label = "About & Legal"
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Data Providers Card
            DataProvidersCard(
                modifier = Modifier.padding(horizontal = 24.dp)
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Version
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "PolyStats v1.0.0",
                    color = TextMuted,
                    fontSize = 11.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Premium Analytics Platform",
                    color = TextDark,
                    fontSize = 10.sp
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        // Bottom Navigation
        BottomNav(
            activeItem = NavItem.SETTINGS,
            onNavigate = onNavigate,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        Text(
            text = title,
            color = TextMuted,
            fontSize = 13.sp,
            letterSpacing = 1.2.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(CardBackground)
                .border(1.dp, CardBorder, RoundedCornerShape(18.dp))
        ) {
            Column(content = content)
        }
    }
}

@Composable
private fun SettingsDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 20.dp),
        thickness = 1.dp,
        color = CardBorder
    )
}

@Composable
private fun DataProvidersCard(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(CardBackground)
            .border(1.dp, CardBorder, RoundedCornerShape(18.dp))
            .padding(20.dp)
    ) {
        Column {
            Text(
                text = "Data Providers",
                color = TextPrimary,
                fontSize = 13.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            // Polymarket
            DataProviderRow(
                icon = "◇",
                iconBackground = Primary.copy(alpha = 0.2f),
                name = "Polymarket",
                description = "Prediction markets",
                isConnected = true
            )
            
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                thickness = 1.dp,
                color = CardBorder
            )
            
            // Polygon
            DataProviderRow(
                icon = "⬡",
                iconBackground = 0xFF8247E5.let { androidx.compose.ui.graphics.Color(it).copy(alpha = 0.2f) },
                name = "Polygon",
                description = "Blockchain data",
                isConnected = true
            )
        }
    }
}

@Composable
private fun DataProviderRow(
    icon: String,
    iconBackground: androidx.compose.ui.graphics.Color,
    name: String,
    description: String,
    isConnected: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(iconBackground),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = icon,
                    fontSize = 14.sp
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column {
                Text(
                    text = name,
                    color = TextPrimary,
                    fontSize = 13.sp
                )
                Text(
                    text = description,
                    color = TextMuted,
                    fontSize = 10.sp
                )
            }
        }
        
        // Status indicator
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(if (isConnected) Success else Error)
        )
    }
}
