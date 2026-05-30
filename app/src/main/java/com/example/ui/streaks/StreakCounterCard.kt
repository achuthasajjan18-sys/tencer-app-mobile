package com.example.ui.streaks

import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.theme.*

@Composable
fun StreakCounterCard(
    currentStreak: Int,
    modifier: Modifier = Modifier
) {
    var animateStarted by remember { mutableStateOf(false) }
    LaunchedEffect(currentStreak) {
        animateStarted = true
    }

    val animatedCount by animateIntAsState(
        targetValue = if (animateStarted) currentStreak else 0,
        animationSpec = tween(durationMillis = 1000)
    )

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = BrandCard),
        border = BorderStroke(1.dp, BrandBorder),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Active Streak",
                tint = AccentOrange,
                modifier = Modifier.size(56.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (currentStreak > 0) "$animatedCount" else "0",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold,
                fontFamily = displayFont,
                color = BrandWhite
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = if (currentStreak > 0) "Day Streak" else "Start your streak today!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.SemiBold,
                color = BrandWhite
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (currentStreak > 0) "Keep going! You're on a roll." else "Consistent daily DSA practice guarantees mastery.",
                style = MaterialTheme.typography.bodyMedium,
                color = BrandMuted,
                fontWeight = FontWeight.Normal
            )
        }
    }
}
