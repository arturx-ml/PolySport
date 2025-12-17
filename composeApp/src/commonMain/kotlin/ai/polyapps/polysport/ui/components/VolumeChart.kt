package ai.polyapps.polysport.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.dp
import ai.polyapps.polysport.ui.theme.Primary

data class VolumePoint(
    val date: String,
    val volume: Long
)

@Composable
fun VolumeChart(
    data: List<VolumePoint>,
    modifier: Modifier = Modifier
) {
    if (data.isEmpty()) return
    
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {
        val width = size.width
        val height = size.height
        val padding = 4f
        val barSpacing = 4f
        
        val maxVolume = data.maxOfOrNull { it.volume }?.toFloat() ?: 1f
        val barWidth = (width - padding * 2 - barSpacing * (data.size - 1)) / data.size
        
        data.forEachIndexed { index, point ->
            val barHeight = (point.volume / maxVolume) * (height - padding * 2)
            val x = padding + index * (barWidth + barSpacing)
            val y = height - padding - barHeight
            
            drawRoundRect(
                color = Primary,
                topLeft = Offset(x, y),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(4f, 4f)
            )
        }
    }
}
