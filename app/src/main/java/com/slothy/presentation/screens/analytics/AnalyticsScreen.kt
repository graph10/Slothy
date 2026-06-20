package com.slothy.presentation.screens.analytics

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.slothy.core.theme.GradientEnd
import com.slothy.core.theme.GradientStart
import com.slothy.core.theme.GreenGradientEnd
import com.slothy.core.theme.GreenGradientStart
import com.slothy.core.theme.OrangePrimary
import com.slothy.presentation.components.AnimatedCounter
import com.slothy.presentation.components.BarChart
import com.slothy.presentation.components.BarData
import com.slothy.presentation.components.LineChart
import com.slothy.presentation.components.ShimmerCard

@Composable
fun AnalyticsScreen(
    viewModel: AnalyticsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val tabs = listOf("Daily", "Weekly", "Monthly")

    LaunchedEffect(Unit) {
        viewModel.loadAnalytics()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Header
        Text(
            text = "Analytics",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            ),
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Summary Stats Row
        if (uiState.isLoading) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                repeat(2) {
                    ShimmerCard(modifier = Modifier.weight(1f), height = 80.dp)
                }
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SummaryStatCard(
                    title = "Total Steps",
                    value = uiState.totalSteps.toString(),
                    icon = Icons.Default.DirectionsWalk,
                    gradientColors = listOf(OrangePrimary, GradientEnd),
                    modifier = Modifier.weight(1f)
                )
                SummaryStatCard(
                    title = "Avg Steps",
                    value = uiState.averageSteps.toString(),
                    icon = Icons.Default.Star,
                    gradientColors = listOf(MaterialTheme.colorScheme.secondary, GreenGradientEnd),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SummaryStatCard(
                    title = "Distance",
                    value = "%.1f km".format(uiState.totalDistance),
                    icon = Icons.Default.LocationOn,
                    gradientColors = listOf(MaterialTheme.colorScheme.tertiary, MaterialTheme.colorScheme.secondary),
                    modifier = Modifier.weight(1f)
                )
                SummaryStatCard(
                    title = "Calories",
                    value = "${uiState.totalCalories} kcal",
                    icon = Icons.Default.LocalFireDepartment,
                    gradientColors = listOf(
                        MaterialTheme.colorScheme.error,
                        MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Charts Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                // Tabs
                TabRow(
                    selectedTabIndex = uiState.selectedTab,
                    containerColor = MaterialTheme.colorScheme.surface,
                    indicator = { tabPositions ->
                        if (tabPositions.isNotEmpty()) {
                            TabRowDefaults.SecondaryIndicator(
                                modifier = Modifier.tabIndicatorOffset(tabPositions[uiState.selectedTab]),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = uiState.selectedTab == index,
                            onClick = { viewModel.onTabSelected(index) },
                            text = {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontWeight = if (uiState.selectedTab == index)
                                            FontWeight.SemiBold else FontWeight.Normal
                                    )
                                )
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Chart Title
                val chartTitle = when (uiState.selectedTab) {
                    0 -> "Steps Overview"
                    1 -> "Weekly Comparison"
                    else -> "Activity Trend"
                }

                Text(
                    text = chartTitle,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Chart Content
                if (uiState.isLoading) {
                    ShimmerCard(height = 160.dp)
                } else {
                    when (uiState.selectedTab) {
                        0 -> {
                            val barData = uiState.dailySteps.zip(uiState.dailyLabels) { value, label ->
                                BarData(label = label, value = value)
                            }
                            if (barData.isNotEmpty()) {
                                BarChart(
                                    data = barData,
                                    barColor = OrangePrimary,
                                    maxHeight = 160
                                )
                            } else {
                                EmptyChartMessage()
                            }
                        }
                        1 -> {
                            val barData = uiState.weeklySteps.zip(uiState.weeklyLabels) { value, label ->
                                BarData(label = label, value = value)
                            }
                            if (barData.isNotEmpty()) {
                                BarChart(
                                    data = barData,
                                    barColor = MaterialTheme.colorScheme.secondary,
                                    maxHeight = 160
                                )
                            } else {
                                EmptyChartMessage()
                            }
                        }
                        else -> {
                            if (uiState.monthlySteps.isNotEmpty()) {
                                LineChart(
                                    data = uiState.monthlySteps,
                                    lineColor = MaterialTheme.colorScheme.primary,
                                    height = 160.dp
                                )
                            } else {
                                EmptyChartMessage()
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Best Day
                if (!uiState.isLoading && uiState.bestSteps > 0) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Best: ${uiState.bestSteps} steps",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun SummaryStatCard(
    title: String,
    value: String,
    icon: ImageVector,
    gradientColors: List<Color>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(
                        brush = Brush.linearGradient(gradientColors),
                        shape = RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            AnimatedCounter(
                target = value.replace(",", "").replace("[^0-9]".toRegex(), "").toIntOrNull() ?: 0,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@Composable
private fun EmptyChartMessage() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "No data available. Generate data in Settings.",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
    }
}
