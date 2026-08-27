package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AnalyticsEvent
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun TelemetryMetricCard(
    title: String,
    value: String,
    changeText: String,
    isPositive: Boolean,
    icon: ImageVector,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceDarkNavy)
            .border(1.dp, SurfaceCardBorder, RoundedCornerShape(12.dp))
            .padding(14.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    color = TextSecondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(accentColor.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = value,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Black
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isPositive) Icons.Default.TrendingUp else Icons.Default.TrendingDown,
                    contentDescription = null,
                    tint = if (isPositive) EmeraldSuccess else RedAccent,
                    modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = changeText,
                    color = if (isPositive) EmeraldSuccess else RedAccent,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun RealtimeTrafficLineChart(
    points: List<Float>,
    modifier: Modifier = Modifier,
    lineColor: Color = CyanAccent
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow"
    )

    Canvas(modifier = modifier.fillMaxWidth().height(140.dp)) {
        if (points.isEmpty()) return@Canvas

        val w = size.width
        val h = size.height
        val paddingHorizontal = 16f
        val paddingVertical = 20f
        val chartW = w - paddingHorizontal * 2
        val chartH = h - paddingVertical * 2

        val minVal = (points.minOrNull() ?: 0f) * 0.9f
        val maxVal = (points.maxOrNull() ?: 100f) * 1.05f
        val range = (maxVal - minVal).coerceAtLeast(1f)

        // Draw horizontal subtle grid lines
        val gridLines = 3
        for (i in 0..gridLines) {
            val y = paddingVertical + (chartH / gridLines) * i
            drawLine(
                color = SurfaceCardBorder.copy(alpha = 0.35f),
                start = Offset(paddingHorizontal, y),
                end = Offset(w - paddingHorizontal, y),
                strokeWidth = 1f
            )
        }

        // Generate Path
        val path = Path()
        val fillPath = Path()
        val stepX = chartW / (points.size - 1).coerceAtLeast(1)

        points.forEachIndexed { index, point ->
            val x = paddingHorizontal + index * stepX
            val normalizedY = 1f - ((point - minVal) / range)
            val y = paddingVertical + normalizedY * chartH

            if (index == 0) {
                path.moveTo(x, y)
                fillPath.moveTo(x, h - paddingVertical)
                fillPath.lineTo(x, y)
            } else {
                val prevX = paddingHorizontal + (index - 1) * stepX
                val prevNormalizedY = 1f - ((points[index - 1] - minVal) / range)
                val prevY = paddingVertical + prevNormalizedY * chartH

                val cx1 = prevX + (x - prevX) / 2
                val cy1 = prevY
                val cx2 = prevX + (x - prevX) / 2
                val cy2 = y

                path.cubicTo(cx1, cy1, cx2, cy2, x, y)
                fillPath.cubicTo(cx1, cy1, cx2, cy2, x, y)
            }
        }

        // Complete fill path
        fillPath.lineTo(w - paddingHorizontal, h - paddingVertical)
        fillPath.close()

        // Draw Fill with Gradient
        val fillBrush = Brush.verticalGradient(
            colors = listOf(
                lineColor.copy(alpha = 0.35f * glowAlpha),
                lineColor.copy(alpha = 0.05f),
                Color.Transparent
            ),
            startY = paddingVertical,
            endY = h
        )
        drawPath(path = fillPath, brush = fillBrush)

        // Draw Line
        drawPath(
            path = path,
            color = lineColor,
            style = Stroke(width = 3.5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        // Draw active pulse point on the latest reading
        val lastIndex = points.size - 1
        val lastX = paddingHorizontal + lastIndex * stepX
        val lastNormalizedY = 1f - ((points.last() - minVal) / range)
        val lastY = paddingVertical + lastNormalizedY * chartH

        drawCircle(
            color = lineColor.copy(alpha = 0.3f),
            radius = 10f * glowAlpha,
            center = Offset(lastX, lastY)
        )
        drawCircle(
            color = Color.White,
            radius = 4f,
            center = Offset(lastX, lastY)
        )
    }
}

@Composable
fun CoursePopularityBarChart(
    items: List<Pair<String, Float>>, // Name to percentage (0..100)
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        val barColors = listOf(ElectricBlue, EmeraldSuccess, PurpleTech, AmberAccent, CyanAccent)

        items.forEachIndexed { index, (label, percent) ->
            val color = barColors[index % barColors.size]
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = label,
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "${percent.toInt()}%",
                        color = color,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Progress track
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(SurfaceCard)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = (percent / 100f).coerceIn(0.05f, 1f))
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(4.dp))
                            .background(
                                Brush.horizontalGradient(
                                    listOf(color.copy(alpha = 0.7f), color)
                                )
                            )
                    )
                }
            }
        }
    }
}

@Composable
fun LiveTelemetryFeedItem(
    event: AnalyticsEvent,
    modifier: Modifier = Modifier
) {
    val sdf = remember { SimpleDateFormat("HH:mm:ss", Locale.getDefault()) }
    val formattedTime = remember(event.timestamp) { sdf.format(Date(event.timestamp)) }
    val tagColor = remember(event.tagColorHex) {
        try {
            Color(android.graphics.Color.parseColor(event.tagColorHex))
        } catch (_: Exception) {
            CyanAccent
        }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(SurfaceDarkNavy)
            .border(1.dp, SurfaceCardBorder, RoundedCornerShape(8.dp))
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(tagColor)
        )

        Spacer(modifier = Modifier.width(10.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = event.title,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
                Text(
                    text = formattedTime,
                    color = TextMuted,
                    fontSize = 10.sp
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "${event.userLocation} • ${event.detail}",
                color = TextSecondary,
                fontSize = 11.sp,
                maxLines = 1
            )
        }
    }
}
