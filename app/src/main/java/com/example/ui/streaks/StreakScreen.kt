package com.example.ui.streaks

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.ui.dailyChallenge.DailyChallengeCard
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreakScreen(
    navController: NavController,
    viewModel: StreakViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "TENSOR TRACE",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = BrandWhite,
                        letterSpacing = 1.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BrandDark,
                    titleContentColor = BrandWhite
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            
            // Stats Header Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "MY HABIT PATH",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandWhite,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp
                )

                // Quick launch action
                Button(
                    onClick = { viewModel.recordStudyToday() },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                    border = BorderStroke(1.dp, BrandBorder),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("log_today_btn")
                ) {
                    Text(
                        "Study Today ⚡",
                        style = MaterialTheme.typography.labelSmall,
                        color = BrandWhite,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // [StreakCounterCard]
            StreakCounterCard(currentStreak = uiState.currentStreak)

            // Feature 11 Daily Challenge Card
            DailyChallengeCard(
                onWatchAnimation = { navController.navigate("animationViewer") },
                onDoFlashcard = { navController.navigate("flashCards") },
                modifier = Modifier.testTag("streak_daily_challenge")
            )

            // Interactive Navigation Hub Grid
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, BrandBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = BrandCard)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "DISCOVER & TRACK",
                        style = MaterialTheme.typography.labelSmall,
                        color = BrandMuted,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { navController.navigate("progress") },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                            border = BorderStroke(1.dp, BrandBorder),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(54.dp)
                                .testTag("hub_analytics_btn")
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("Analytics", color = BrandWhite, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                Text("📈 Progress", color = BrandWhite, style = MaterialTheme.typography.labelSmall, fontSize = 9.sp)
                            }
                        }
                        Button(
                            onClick = { navController.navigate("achievements") },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                            border = BorderStroke(1.dp, BrandBorder),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(54.dp)
                                .testTag("hub_badges_btn")
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("Badges", color = BrandWhite, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                Text("🏆 Rewards", color = AccentAmber, style = MaterialTheme.typography.labelSmall, fontSize = 9.sp)
                            }
                        }
                        Button(
                            onClick = { navController.navigate("notes") },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                            border = BorderStroke(1.dp, BrandBorder),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(54.dp)
                                .testTag("hub_notes_btn")
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("Notes", color = BrandWhite, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                Text("📝 Notebook", color = AccentPink, style = MaterialTheme.typography.labelSmall, fontSize = 9.sp)
                            }
                        }
                    }
                }
            }

            // [WeeklyProgressBar]
            WeeklyProgressBar(weeklyProgress = uiState.weeklyProgress)

            // [StreakCalendarHeatmap]
            StreakCalendarHeatmap(calendarData = uiState.calendarData)

            // [StreakStatsRow]
            StreakStatsGrid(
                bestStreak = uiState.bestStreak,
                totalDays = uiState.totalDaysStudied
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun WeeklyProgressBar(
    weeklyProgress: List<Boolean>,
    modifier: Modifier = Modifier
) {
    val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = BrandCard),
        border = BorderStroke(1.dp, BrandBorder),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                "THIS WEEK'S TARGET",
                style = MaterialTheme.typography.labelSmall,
                color = BrandMuted,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                days.forEachIndexed { index, day ->
                    val isCompleted = if (index < weeklyProgress.size) weeklyProgress[index] else false
                    val isToday = index == 4 // Hardcoded today as Friday

                    val infiniteTransition = rememberInfiniteTransition()
                    val pulseScale by infiniteTransition.animateFloat(
                        initialValue = if (isToday && !isCompleted) 0.95f else 1f,
                        targetValue = if (isToday && !isCompleted) 1.05f else 1f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(800, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "today_pulse"
                    )

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.scale(pulseScale)
                    ) {
                        Text(
                            text = day,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isToday) BrandWhite else BrandMuted,
                            fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal
                        )

                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isCompleted -> BrandGreenDim
                                        isToday -> BrandCard
                                        else -> BrandCard
                                    }
                                )
                                .border(
                                    width = if (isToday) 2.dp else 1.dp,
                                    color = when {
                                        isCompleted -> BrandGreenDim
                                        isToday -> AccentAmber
                                        else -> BrandBorder
                                    },
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isCompleted) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Day completed",
                                    tint = BrandWhite,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StreakStatsGrid(
    bestStreak: Int,
    totalDays: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            modifier = Modifier.weight(1f),
            colors = CardDefaults.cardColors(containerColor = BrandCard),
            border = BorderStroke(1.dp, BrandBorder),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "BEST STREAK",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandMuted
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$bestStreak Days",
                    style = MaterialTheme.typography.headlineMedium,
                    color = BrandWhite,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = displayFont
                )
            }
        }

        Card(
            modifier = Modifier.weight(1f),
            colors = CardDefaults.cardColors(containerColor = BrandCard),
            border = BorderStroke(1.dp, BrandBorder),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "TOTAL COMPLETED",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandMuted
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$totalDays Days",
                    style = MaterialTheme.typography.headlineMedium,
                    color = BrandWhite,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = displayFont
                )
            }
        }
    }
}
