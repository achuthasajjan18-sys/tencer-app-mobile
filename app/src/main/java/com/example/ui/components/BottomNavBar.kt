package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Streaks : BottomNavItem("streaks", Icons.Default.Star, "Streaks")
    object FlashCards : BottomNavItem("flashCards", Icons.Default.List, "Flashcards")
    object Animation : BottomNavItem("animationViewer", Icons.Default.PlayArrow, "Animation")
    object Doubt : BottomNavItem("doubt", Icons.Default.Info, "Doubt QA")
}

@Composable
fun BottomNavBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    val items = listOf(
        BottomNavItem.Streaks,
        BottomNavItem.FlashCards,
        BottomNavItem.Animation,
        BottomNavItem.Doubt
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 32.dp, vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .wrapContentWidth()
                .height(64.dp)
                .clip(RoundedCornerShape(40.dp))
                .background(Color(0xFF111118))
                .border(
                    width = 0.5.dp,
                    color = Color(0xFF1F2937),
                    shape = RoundedCornerShape(40.dp)
                )
                .padding(horizontal = 20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxHeight(),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEach { item ->
                    val isActive = currentRoute == item.route

                    val iconSize by animateDpAsState(
                        targetValue = if (isActive) 26.dp else 22.dp,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        ),
                        label = "iconSize"
                    )

                    val bgAlpha by animateFloatAsState(
                        targetValue = if (isActive) 1f else 0f,
                        animationSpec = tween(200),
                        label = "bgAlpha"
                    )

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(
                                Color(0xFF00CC6A).copy(alpha = bgAlpha * 0.12f)
                            )
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) { onNavigate(item.route) },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.label,
                            tint = if (isActive)
                                Color(0xFF00CC6A)
                            else
                                Color(0xFF6B7280),
                            modifier = Modifier.size(iconSize)
                        )
                    }
                }
            }
        }
    }
}
