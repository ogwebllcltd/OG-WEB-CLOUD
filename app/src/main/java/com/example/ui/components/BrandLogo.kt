package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun BrandLogo(
    modifier: Modifier = Modifier,
    showSubtitle: Boolean = true,
    onClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Custom Canvas Logo Mark representing the interlocking colorful infinity/cloud loops
        Canvas(modifier = Modifier.size(36.dp)) {
            val w = size.width
            val h = size.height
            val stroke = 4.5f

            // Left loop (Red & Yellow gradient)
            val redOrangeBrush = Brush.linearGradient(
                colors = listOf(Color(0xFFFF3D00), Color(0xFFFFAB00)),
                start = Offset(0f, 0f),
                end = Offset(w * 0.6f, h)
            )
            drawArc(
                brush = redOrangeBrush,
                startAngle = 90f,
                sweepAngle = 270f,
                useCenter = false,
                topLeft = Offset(w * 0.05f, h * 0.15f),
                size = Size(w * 0.55f, h * 0.7f),
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )

            // Right loop (Blue & Green gradient)
            val blueGreenBrush = Brush.linearGradient(
                colors = listOf(Color(0xFF0070F3), Color(0xFF00E676)),
                start = Offset(w * 0.4f, 0f),
                end = Offset(w, h)
            )
            drawArc(
                brush = blueGreenBrush,
                startAngle = 270f,
                sweepAngle = 270f,
                useCenter = false,
                topLeft = Offset(w * 0.4f, h * 0.15f),
                size = Size(w * 0.55f, h * 0.7f),
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )

            // Center connecting arc
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(CyanAccent, Color.Transparent),
                    center = Offset(w * 0.5f, h * 0.5f),
                    radius = w * 0.25f
                ),
                radius = w * 0.12f,
                center = Offset(w * 0.5f, h * 0.5f)
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Column(verticalArrangement = Arrangement.Center) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "OG WEB CLOUD",
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontSize = 16.sp,
                    letterSpacing = 0.5.sp
                )
            }
            if (showSubtitle) {
                Text(
                    text = "GATEWAY TO DIGITAL EXCELLENCE",
                    color = TextSecondary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 7.5.sp,
                    letterSpacing = 0.8.sp
                )
            }
        }
    }
}
