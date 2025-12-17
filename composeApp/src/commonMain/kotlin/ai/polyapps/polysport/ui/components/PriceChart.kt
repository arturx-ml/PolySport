package ai.polyapps.polysport.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import ai.polyapps.polysport.ui.theme.Success
import ai.polyapps.polysport.ui.theme.Error

data class PricePoint(
    val date: String,
    val yes: Int,
    val no: Int
)

@Composable
fun PriceChart(
    data: List<PricePoint>,
    modifier: Modifier = Modifier
) {
    if (data.isEmpty()) return
    
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(150.dp)
    ) {
        val width = size.width
        val height = size.height
        val padding = 8f
        
        val yesValues = data.map { it.yes.toFloat() }
        val noValues = data.map { it.no.toFloat() }
        
        val minValue = 0f
        val maxValue = 100f
        val range = maxValue - minValue
        
        val stepX = (width - padding * 2) / (data.size - 1).coerceAtLeast(1)
        
        // Draw YES line
        val yesPath = Path()
        yesValues.forEachIndexed { index, value ->
            val x = padding + index * stepX
            val y = height - padding - ((value - minValue) / range * (height - padding * 2))
            
            if (index == 0) {
                yesPath.moveTo(x, y)
            } else {
                yesPath.lineTo(x, y)
            }
        }
        
        drawPath(
            path = yesPath,
            color = Success,
            style = Stroke(width = 2.5f, cap = StrokeCap.Round)
        )
        
        // Draw NO line
        val noPath = Path()
        noValues.forEachIndexed { index, value ->
            val x = padding + index * stepX
            val y = height - padding - ((value - minValue) / range * (height - padding * 2))
            
            if (index == 0) {
                noPath.moveTo(x, y)
            } else {
                noPath.lineTo(x, y)
            }
        }
        
        drawPath(
            path = noPath,
            color = Error,
            style = Stroke(width = 2.5f, cap = StrokeCap.Round)
        )
    }
}
