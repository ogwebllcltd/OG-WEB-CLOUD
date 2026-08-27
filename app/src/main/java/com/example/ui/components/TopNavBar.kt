package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.User
import com.example.data.model.UserRole
import com.example.ui.theme.*
import com.example.ui.viewmodel.NavSection

@Composable
fun TopNavBar(
    currentSection: NavSection,
    currentUser: User?,
    onNavClick: (NavSection) -> Unit,
    onApplyClick: () -> Unit,
    onAuthClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(BgDarkNavy)
            .border(width = 1.dp, color = SurfaceCardBorder.copy(alpha = 0.5f))
    ) {
        // Main Navigation Bar Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Brand Logo
            BrandLogo(
                onClick = { onNavClick(NavSection.HOME) },
                modifier = Modifier.testTag("brand_logo_button")
            )

            // Right Action Controls
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Phone Contact Pill
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(SurfaceDarkNavy)
                        .border(1.dp, SurfaceCardBorder, RoundedCornerShape(20.dp))
                        .clickable {
                            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+2347074195264"))
                            try {
                                context.startActivity(intent)
                            } catch (_: Exception) {}
                        }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .testTag("phone_contact_button"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Phone,
                        contentDescription = "Call Support",
                        tint = EmeraldSuccess,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "+234 7074195264",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                // User Auth Avatar / Sign In Button
                if (currentUser != null) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(
                                when (currentUser.role) {
                                    UserRole.ADMIN -> RedAccent.copy(alpha = 0.2f)
                                    UserRole.INSTRUCTOR -> PurpleTech.copy(alpha = 0.2f)
                                    UserRole.STUDENT -> ElectricBlue.copy(alpha = 0.2f)
                                }
                            )
                            .border(
                                1.dp,
                                when (currentUser.role) {
                                    UserRole.ADMIN -> RedAccent
                                    UserRole.INSTRUCTOR -> PurpleTech
                                    UserRole.STUDENT -> ElectricBlue
                                },
                                RoundedCornerShape(20.dp)
                            )
                            .clickable { onAuthClick() }
                            .padding(horizontal = 8.dp, vertical = 5.dp)
                            .testTag("user_profile_pill"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(
                                    when (currentUser.role) {
                                        UserRole.ADMIN -> RedAccent
                                        UserRole.INSTRUCTOR -> PurpleTech
                                        UserRole.STUDENT -> ElectricBlue
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = currentUser.avatarInitials,
                                color = Color.White,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = currentUser.fullName.split(" ").firstOrNull() ?: "User",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                } else {
                    TextButton(
                        onClick = onAuthClick,
                        modifier = Modifier
                            .height(34.dp)
                            .testTag("login_button")
                    ) {
                        Text(
                            text = "Log In",
                            color = CyanAccent,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                // Apply Now Primary Button
                Button(
                    onClick = onApplyClick,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier
                        .height(34.dp)
                        .testTag("apply_now_header_button")
                ) {
                    Text(
                        text = "Apply Now",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = Color.White
                    )
                }
            }
        }

        // Horizontal Navigation Strip
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val navItems = listOf(
                NavSection.HOME to "Home",
                NavSection.COURSES to "Courses",
                NavSection.ADMISSIONS to "Admissions",
                NavSection.AI_COPILOT to "AI Copilot",
                NavSection.ANALYTICS to "Live Analytics"
            )

            navItems.forEach { (section, label) ->
                val isSelected = currentSection == section
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .then(
                            if (isSelected) {
                                Modifier.background(SurfaceDarkNavy)
                            } else {
                                Modifier
                            }
                        )
                        .clickable { onNavClick(section) }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .testTag("nav_tab_${label.lowercase().replace(" ", "_")}")
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = label,
                            color = if (isSelected) CyanAccent else TextSecondary,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.sp
                        )
                        if (isSelected) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(2.dp)
                                    .background(CyanAccent, RoundedCornerShape(1.dp))
                            )
                        }
                    }
                }
            }
        }
    }
}
