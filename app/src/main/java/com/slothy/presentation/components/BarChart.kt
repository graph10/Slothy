package com.slothy.presentation.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BarChart(
    data: List<BarData>,
    modifier: Modifier = Modifier,
    barColor: Color = MaterialTheme.colorScheme.primary,
    maxHeight: Int = 150
) {
    if (data.isEmpty()) return

    val maxValue = data.maxOfOrNull { it.value }?.toFloat() ?: 1f

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(maxHeight.dp)
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Bottom
    ) {
        data.forEachIndexed { index, item ->
            BarItem(
                data = item,
                maxValue = maxValue,
                barColor = barColor,
                maxHeight = maxHeight,
                index = index
            )
        }
    }
}

@Composable
private fun BarItem(
    data: BarData,
    maxValue: Float,
    barColor: Color,
    maxHeight: Int,
    index: Int
) {
    var startAnimation by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(data.value) {
        kotlinx.coroutines.delay(index * 50L)
        startAnimation = 1f
    }

    val animatedProgress by animateFloatAsState(
        targetValue = startAnimation,
        animationSpec = tween(600, easing = FastOutSlowInEasing),
        label = "bar_animation_$index"
    )

    val barHeightPercent = if (maxValue > 0) (data.value / maxValue) * 0.85f else 0f

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(36.dp)
    ) {
        Text(
            text = formatValue(data.value),
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 9.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            textAlign = TextAlign.Center,
            maxLines = 1
        )

        Spacer(modifier = Modifier.height(4.dp))

        Box(
            modifier = Modifier
                .fillMaxHeight(barHeightPercent * animatedProgress)
                .width(28.dp)
                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            barColor,
                            barColor.copy(alpha = 0.7f)
                        )
                    )
                )
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = data.label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            textAlign = TextAlign.Center,
            maxLines = 1
        )
    }
}

private fun formatValue(value: Float): String {
    return when {
        value >= 1000 -> "${(value / 1000).toInt()}k"
        else -> "${value.toInt()}"
    }
}

data class BarData(
    val label: String,
    val value: Float
)
