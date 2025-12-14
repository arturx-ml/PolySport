package ai.polyapps.polysport.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import ai.polyapps.polysport.ui.theme.Primary

@Composable
fun MiniSparkline(
    data: List<Float>,
    modifier: Modifier = Modifier
) {
    if (data.isEmpty()) return
    
    val lineColor = Primary
    
    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        
        val minValue = data.minOrNull() ?: 0f
        val maxValue = data.maxOrNull() ?: 100f
        val range = (maxValue - minValue).coerceAtLeast(1f)
        
        val stepX = width / (data.size - 1).coerceAtLeast(1)
        
        val path = Path()
        
        data.forEachIndexed { index, value ->
            val x = index * stepX
            val y = height - ((value - minValue) / range * height)
            
            if (index == 0) {
                path.moveTo(x, y)
            } else {
                path.lineTo(x, y)
            }
        }
        
        drawPath(
            path = path,
            color = lineColor,
            style = Stroke(
                width = 2f,
                cap = StrokeCap.Round
            )
        )
    }
}
