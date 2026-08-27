package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.MainViewModel

@Composable
fun AnalyticsScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val metric by viewModel.realtimeMetric.collectAsStateWithLifecycle()
    val events by viewModel.recentAnalytics.collectAsStateWithLifecycle()
    val selectedTimeframe by viewModel.selectedAnalyticsTimeframe.collectAsStateWithLifecycle()

    val infiniteTransition = rememberInfiniteTransition(label = "beacon")
    val beaconAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "beaconAlpha"
    )

    // Simulated dynamic curve points based on active learners
    val chartPoints = remember(metric.activeLearners, selectedTimeframe) {
        when (selectedTimeframe) {
            "Real-Time" -> listOf(
                3100f, 3180f, 3250f, 3190f, 3340f, 3290f, 3420f,
                metric.activeLearners.toFloat()
            )
            "Today" -> listOf(1800f, 2200f, 3100f, 4400f, 4910f, 4100f, 3482f)
            "7 Days" -> listOf(24000f, 28500f, 31200f, 29800f, 35400f, 39100f, 42850f)
            else -> listOf(12000f, 18000f, 24000f, 31000f, 38000f, 42850f)
        }
    }

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(BgDarkNavy)
            .padding(16.dp)
            .testTag("analytics_screen")
    ) {
        // Top Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(EmeraldSuccess.copy(alpha = beaconAlpha))
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "LIVE TELEMETRY STREAM",
                        color = EmeraldSuccess,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.8.sp
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Analytics & Performance",
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontSize = 22.sp
                )
            }

            // Server Uptime Chip
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(SurfaceDarkNavy)
                    .border(1.dp, SurfaceCardBorder, RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Speed,
                    contentDescription = null,
                    tint = CyanAccent,
                    modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${metric.serverLatencyMs}ms",
                    color = Color.White,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Timeframe Selector Chips
        val timeframes = listOf("Real-Time", "Today", "7 Days", "30 Days", "1 Year")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            timeframes.forEach { tf ->
                val isSelected = selectedTimeframe == tf
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) ElectricBlue else SurfaceDarkNavy)
                        .border(1.dp, if (isSelected) ElectricBlueHover else SurfaceCardBorder, RoundedCornerShape(8.dp))
                        .clickable { viewModel.setAnalyticsTimeframe(tf) }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                        .testTag("timeframe_chip_${tf.lowercase().replace(" ", "_")}")
                ) {
                    Text(
                        text = tf,
                        color = if (isSelected) Color.White else TextSecondary,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Metric Cards 2x2 Grid
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TelemetryMetricCard(
                    title = "Active Learners Now",
                    value = String.format("%,d", metric.activeLearners),
                    changeText = "+12.4% vs last hr",
                    isPositive = true,
                    icon = Icons.Default.Bolt,
                    accentColor = CyanAccent,
                    modifier = Modifier.weight(1f)
                )
                TelemetryMetricCard(
                    title = "Daily Peak Active",
                    value = String.format("%,d", metric.peakToday),
                    changeText = "+18.2% peak",
                    isPositive = true,
                    icon = Icons.Default.TrendingUp,
                    accentColor = EmeraldSuccess,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TelemetryMetricCard(
                    title = "Total Course Enrollments",
                    value = String.format("%,d", metric.totalEnrollments),
                    changeText = "+24.8% YoY",
                    isPositive = true,
                    icon = Icons.Default.School,
                    accentColor = PurpleTech,
                    modifier = Modifier.weight(1f)
                )
                TelemetryMetricCard(
                    title = "Admissions Conversion",
                    value = "${metric.admissionRate}%",
                    changeText = "+4.1% qualified",
                    isPositive = true,
                    icon = Icons.Default.Verified,
                    accentColor = AmberAccent,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Live Traffic Chart Section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(SurfaceDarkNavy)
                .border(1.dp, SurfaceCardBorder, RoundedCornerShape(14.dp))
                .padding(16.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Live Concurrent Traffic & Engagements",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Streaming live telemetry data points every 4 seconds",
                            color = TextSecondary,
                            fontSize = 11.sp
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(SurfaceCard)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(text = "LIVE", color = EmeraldSuccess, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                RealtimeTrafficLineChart(
                    points = chartPoints,
                    lineColor = CyanAccent
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Course Popularity Breakdown Bar Chart
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(SurfaceDarkNavy)
                .border(1.dp, SurfaceCardBorder, RoundedCornerShape(14.dp))
                .padding(16.dp)
        ) {
            Column {
                Text(
                    text = "Enrollment Share by Curriculum Track",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = "Distribution across 20+ professional programs",
                    color = TextSecondary,
                    fontSize = 11.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                val courseShares = listOf(
                    "Advanced Software Engineering (Flagship)" to 38f,
                    "Applied AI & Machine Learning" to 26f,
                    "Cloud Infrastructure & DevOps" to 18f,
                    "Cybersecurity Defense & SOC" to 11f,
                    "Native Android & Cross-Platform" to 7f
                )

                CoursePopularityBarChart(items = courseShares)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Global Learner Geography & Tech Stack distribution
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Demographics Box
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(SurfaceDarkNavy)
                    .border(1.dp, SurfaceCardBorder, RoundedCornerShape(14.dp))
                    .padding(14.dp)
            ) {
                Column {
                    Text(
                        text = "Learner Geography",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    val regions = listOf(
                        "West Africa" to "54%",
                        "East Africa" to "18%",
                        "UK & Europe" to "16%",
                        "North America" to "12%"
                    )
                    regions.forEach { (reg, pct) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = reg, color = TextSecondary, fontSize = 11.sp)
                            Text(text = pct, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }
                }
            }

            // Infrastructure Health Box
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(SurfaceDarkNavy)
                    .border(1.dp, SurfaceCardBorder, RoundedCornerShape(14.dp))
                    .padding(14.dp)
            ) {
                Column {
                    Text(
                        text = "System Health",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    val healths = listOf(
                        "SLA Uptime" to "99.99%",
                        "API Gateway" to "Healthy",
                        "CDN Edge" to "Optimal",
                        "AI Copilot" to "Active"
                    )
                    healths.forEach { (lbl, valStr) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = lbl, color = TextSecondary, fontSize = 11.sp)
                            Text(text = valStr, color = EmeraldSuccess, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Real-Time Event Log Feed
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(SurfaceDarkNavy)
                .border(1.dp, SurfaceCardBorder, RoundedCornerShape(14.dp))
                .padding(16.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Live Telemetry Feed",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Text(
                        text = "Auto-refreshing",
                        color = TextMuted,
                        fontSize = 10.sp
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                if (events.isEmpty()) {
                    Text(
                        text = "Listening for live telemetry...",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        events.take(6).forEach { event ->
                            LiveTelemetryFeedItem(event = event)
                        }
                    }
                }
            }
        }
    }
}
