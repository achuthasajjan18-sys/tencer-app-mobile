package com.example.ui.progress

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(
    navController: Any,
    viewModel: ProgressViewModel,
    onBackClick: () -> Unit
) {
    val progressState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Live Analytics",
                        style = MaterialTheme.typography.headlineMedium,
                        color = BrandWhite
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Go back",
                            tint = BrandWhite
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BrandDark
                )
            )
        },
        containerColor = BrandDark
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            
            // Total Mastery Rings Card (Cumulative Pattern Knowledge)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, BrandBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = BrandCard)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "ALGORITHM KNOWLEDGE MASTERY",
                        style = MaterialTheme.typography.labelSmall,
                        color = BrandMuted,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    val ratioFraction = if (progressState.totalPatterns > 0) {
                        progressState.masteredPatternsCount.toFloat() / progressState.totalPatterns.toFloat()
                    } else 0f

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.size(150.dp)
                    ) {
                        val scaleProgress by animateFloatAsState(
                            targetValue = ratioFraction,
                            animationSpec = tween(1200, easing = FastOutSlowInEasing),
                            label = "ring_progress"
                        )

                        Canvas(modifier = Modifier.size(140.dp)) {
                            // Grey guide ring
                            drawArc(
                                color = BrandBorder,
                                startAngle = 0f,
                                sweepAngle = 360f,
                                useCenter = false,
                                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
                            )
                            // Mastery Green ring
                            drawArc(
                                color = BrandGreenDim,
                                startAngle = -90f,
                                sweepAngle = scaleProgress * 360f,
                                useCenter = false,
                                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
                            )
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "${(ratioFraction * 100).toInt()}%",
                                style = MaterialTheme.typography.headlineMedium,
                                color = BrandWhite,
                                fontWeight = FontWeight.Bold,
                                fontFamily = displayFont
                            )
                            Text(
                                text = "COMPLETE",
                                style = MaterialTheme.typography.labelSmall,
                                color = BrandWhite,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 2.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Total Cards", color = BrandMuted, style = MaterialTheme.typography.labelSmall)
                            Text("${progressState.totalPatterns}", color = BrandWhite, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Mastered Patterns", color = BrandMuted, style = MaterialTheme.typography.labelSmall)
                            Text("${progressState.masteredPatternsCount}", color = BrandWhite, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }

            // Streak Metrics Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, BrandBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = BrandCard)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Streak",
                        tint = AccentAmber,
                        modifier = Modifier.size(44.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "STREAK MULTIPLIER",
                            style = MaterialTheme.typography.labelSmall,
                            color = AccentAmber,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${progressState.currentStreak} Studying Days",
                            style = MaterialTheme.typography.headlineMedium,
                            color = BrandWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "Keep completing daily challenges to maintain momentum.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = BrandMuted
                        )
                    }
                }
            }

            // Weekly Study Hours Bar Chart Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, BrandBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = BrandCard)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "WEEKLY COGNITIVE ENGAGEMENT (MINUTES)",
                        style = MaterialTheme.typography.labelSmall,
                        color = BrandMuted,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    val weeklyData = listOf(35f, 45f, 60f, 25f, 50f, 15f, 10f)
                    val maxVal = weeklyData.maxOrNull() ?: 100f
                    val days = listOf("M", "T", "W", "T", "F", "S", "S")

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        weeklyData.forEachIndexed { i, minutes ->
                            val heightRatio = minutes / maxVal
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Bottom,
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .weight(1f)
                            ) {
                                Text(
                                    text = "${minutes.toInt()}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (minutes > 30f) BrandWhite else BrandMuted,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Box(
                                    modifier = Modifier
                                        .width(22.dp)
                                        .fillMaxHeight(heightRatio.coerceAtLeast(0.08f))
                                        .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp, bottomStart = 0.dp, bottomEnd = 0.dp))
                                        .background(if (minutes > 30f) BrandGreenDim else BrandBorder)
                                        .border(
                                            width = 1.dp,
                                            color = if (minutes > 30f) BrandGreenDim else Color.Transparent,
                                            shape = RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp, bottomStart = 0.dp, bottomEnd = 0.dp)
                                        )
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = days[i],
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BrandMuted,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
            }

            // Simple Robust Divider via Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(BrandBorder)
            )

            // Live Performance Diagnostics Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, BrandBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = BrandCard)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "COGNITIVE STRENGTH DIAGNOSTICS",
                        style = MaterialTheme.typography.labelSmall,
                        color = BrandMuted,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    DiagnosticMetricRow("Sliding Window Pattern", "EXCELLENT", BrandGreenDim)
                    DiagnosticMetricRow("Two Pointers Space Reduction", "STABLE", AccentAmber)
                    DiagnosticMetricRow("BFS / Shortest Traversal Layering", "REQUIRES REVIEW", AccentPink)
                }
            }
        }
    }
}

@Composable
fun DiagnosticMetricRow(patternName: String, status: String, statusColor: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(patternName, color = BrandWhite, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        
        Box(
            modifier = Modifier
                .background(statusColor.copy(alpha = 0.15f), RoundedCornerShape(6.dp))
                .border(1.dp, statusColor.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Text(
                text = status,
                color = statusColor,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}
