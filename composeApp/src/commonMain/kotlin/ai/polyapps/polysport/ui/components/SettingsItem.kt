package ai.polyapps.polysport.ui.components

import androidx.compose.foundation.background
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
import ai.polyapps.polysport.ui.theme.*

@Composable
fun SettingsItem(
    icon: String,
    label: String,
    value: String = "",
    enabled: Boolean = true,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (enabled) Modifier.clickable(onClick = onClick) else Modifier
            )
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon box
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Background),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = icon,
                color = Primary,
                fontSize = 16.sp
            )
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        // Label
        Text(
            text = label,
            color = if (enabled) TextPrimary else TextPrimary.copy(alpha = 0.5f),
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )
        
        // Value and chevron
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (value.isNotEmpty()) {
                Text(
                    text = value,
                    color = TextMuted,
                    fontSize = 13.sp
                )
                Spacer(modifier = Modifier.width(12.dp))
            }
            if (enabled) {
                Text(
                    text = "›",
                    color = TextMuted,
                    fontSize = 16.sp
                )
            }
        }
    }
}
