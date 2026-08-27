package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CardMembership
import androidx.compose.material.icons.filled.LaptopMac
import androidx.compose.material.icons.filled.PersonOutline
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

data class WhyChooseItem(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val accentColor: Color
)

@Composable
fun WhyChooseCard(
    item: WhyChooseItem,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceDarkNavy)
            .border(1.dp, SurfaceCardBorder, RoundedCornerShape(12.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(SurfaceCard)
                .border(1.dp, item.accentColor.copy(alpha = 0.4f), RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = null,
                tint = item.accentColor,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.description,
                color = TextSecondary,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                lineHeight = 18.sp
            )
        }
    }
}

val DefaultWhyChooseList = listOf(
    WhyChooseItem(
        title = "Modern Curriculum",
        description = "Developed with industry professionals to ensure students gain the latest in-demand technology skills.",
        icon = Icons.Default.AutoStories,
        accentColor = ElectricBlue
    ),
    WhyChooseItem(
        title = "Expert Instructors",
        description = "Learn from experienced professionals with extensive real-world experience and a passion for mentorship.",
        icon = Icons.Default.PersonOutline,
        accentColor = EmeraldSuccess
    ),
    WhyChooseItem(
        title = "Hands-On Learning",
        description = "Gain practical experience through live projects, coding exercises, case studies, and industry tools.",
        icon = Icons.Default.LaptopMac,
        accentColor = PurpleTech
    ),
    WhyChooseItem(
        title = "Industry Certifications",
        description = "Earn professional certificates that validate your skills and boost employment opportunities.",
        icon = Icons.Default.CardMembership,
        accentColor = AmberAccent
    )
)
