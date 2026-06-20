package com.slothy.presentation.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun LineChart(
    data: List<Float>,
    modifier: Modifier = Modifier,
    lineColor: Color = MaterialTheme.colorScheme.primary,
    fillColor: Color = lineColor.copy(alpha = 0.15f),
    height: Dp = 150.dp,
    strokeWidth: Dp = 3.dp
) {
    if (data.isEmpty()) return

    var startAnimation by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(data) {
        startAnimation = 0f
        kotlinx.coroutines.delay(100)
        startAnimation = 1f
    }

    val animatedProgress by animateFloatAsState(
        targetValue = startAnimation,
        animationSpec = tween(1000, easing = FastOutSlowInEasing),
        label = "line_animation"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .padding(horizontal = 8.dp, vertical = 8.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(height)) {
            if (data.size < 2) return@Canvas

            val width = size.width
            val chartHeight = size.height
            val maxValue = data.maxOrNull() ?: 1f
            val minValue = data.minOrNull() ?: 0f
            val range = (maxValue - minValue).coerceAtLeast(1f)

            val points = data.mapIndexed { index, value ->
                val x = (index.toFloat() / (data.size - 1)) * width
                val y = chartHeight - ((value - minValue) / range) * chartHeight * 0.85f - chartHeight * 0.05f
                Offset(x, y)
            }

            val animatedPoints = points.mapIndexed { index, point ->
                val pointProgress = (animatedProgress * data.size - index).coerceIn(0f, 1f)
                val yOffset = chartHeight - (chartHeight - point.y) * pointProgress
                Offset(point.x, yOffset)
            }

            // Draw filled area
            if (animatedPoints.size >= 2) {
                val fillPath = Path().apply {
                    moveTo(animatedPoints.first().x, chartHeight)
                    animatedPoints.forEach { lineTo(it.x, it.y) }
                    lineTo(animatedPoints.last().x, chartHeight)
                    close()
                }

                drawPath(
                    path = fillPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            fillColor,
                            fillColor.copy(alpha = 0f)
                        ),
                        startY = 0f,
                        endY = chartHeight
                    )
                )
            }

            // Draw line
            if (animatedPoints.size >= 2) {
                val linePath = Path().apply {
                    animatedPoints.forEachIndexed { index, point ->
                        if (index == 0) {
                            moveTo(point.x, point.y)
                        } else {
                            val prev = animatedPoints[index - 1]
                            val midX = (prev.x + point.x) / 2
                            quadraticBezierTo(prev.x, prev.y, midX, (prev.y + point.y) / 2)
                            quadraticBezierTo(midX, (prev.y + point.y) / 2, point.x, point.y)
                        }
                    }
                }

                drawPath(
                    path = linePath,
                    color = lineColor,
                    style = Stroke(
                        width = strokeWidth.toPx(),
                        cap = StrokeCap.Round
                    )
                )
            }

            // Draw points
            animatedPoints.forEachIndexed { index, point ->
                val pointProgress = (animatedProgress * data.size - index).coerceIn(0f, 1f)
                if (pointProgress > 0.5f) {
                    drawCircle(
                        color = Color.White,
                        radius = 5.dp.toPx(),
                        center = point
                    )
                    drawCircle(
                        color = lineColor,
                        radius = 3.dp.toPx(),
                        center = point
                    )
                }
            }
        }
    }
}
