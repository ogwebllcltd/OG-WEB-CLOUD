package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

data class StatItem(
    val value: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val iconBgColor: Color,
    val iconTint: Color
)

@Composable
fun StatCard(
    stat: StatItem,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceDarkNavy)
            .border(1.dp, SurfaceCardBorder, RoundedCornerShape(12.dp))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon Square
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(stat.iconBgColor),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = stat.icon,
                contentDescription = null,
                tint = stat.iconTint,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stat.value,
                color = Color.White,
                fontWeight = FontWeight.Black,
                fontSize = 20.sp
            )
            Text(
                text = stat.title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
            Text(
                text = stat.subtitle,
                color = TextSecondary,
                fontWeight = FontWeight.Normal,
                fontSize = 11.sp
            )
        }
    }
}

val DefaultStats = listOf(
    StatItem(
        value = "7M+",
        title = "Students Trained",
        subtitle = "Empowered learners worldwide",
        icon = Icons.Default.People,
        iconBgColor = StatBlueBg,
        iconTint = ElectricBlue
    ),
    StatItem(
        value = "20+",
        title = "Professional Courses",
        subtitle = "Career-focused I.T. programs",
        icon = Icons.Default.School,
        iconBgColor = StatGreenBg,
        iconTint = EmeraldSuccess
    ),
    StatItem(
        value = "10+",
        title = "Years of Excellence",
        subtitle = "Decade of digital training",
        icon = Icons.Default.EmojiEvents,
        iconBgColor = StatPurpleBg,
        iconTint = PurpleTech
    ),
    StatItem(
        value = "40+",
        title = "Technologies Covered",
        subtitle = "Latest tools & frameworks",
        icon = Icons.Default.Code,
        iconBgColor = StatAmberBg,
        iconTint = AmberAccent
    )
)
