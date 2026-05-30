package com.example.ui.achievements

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.domain.model.Achievement
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AchievementsScreen(
    navController: Any,
    viewModel: AchievementViewModel,
    onBackClick: () -> Unit
) {
    val items by viewModel.achievements.collectAsState()
    val recentlyUnlocked by viewModel.recentlyUnlocked.collectAsState()

    val totalCount = items.size
    val unlockedCount = items.count { it.isUnlocked }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Achievements",
                            style = MaterialTheme.typography.headlineMedium,
                            color = BrandWhite
                        )
                        Text(
                            text = "$unlockedCount / $totalCount unlocked",
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandMuted
                        )
                    }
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
                .padding(16.dp)
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(items) { ach ->
                    AchievementGridCard(ach) {
                        viewModel.unlockAchievement(ach.id)
                    }
                }
            }
        }

        recentlyUnlocked?.let { ach ->
            AchievementUnlockDialog(
                achievement = ach,
                onDismiss = { viewModel.dismissUnlockDialog() }
            )
        }
    }
}

@OptIn(ExperimentalCardApi::class)
@Composable
fun AchievementGridCard(ach: Achievement, onUnlockClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clip(RoundedCornerShape(12.dp))
            .border(
                1.dp,
                if (ach.isUnlocked) BrandGreenDim else BrandBorder,
                RoundedCornerShape(12.dp)
            ),
        colors = CardDefaults.cardColors(containerColor = BrandCard),
        onClick = { if (!ach.isUnlocked) onUnlockClick() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        if (ach.isUnlocked) BrandDark else BrandBorder,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(ach.icon, fontSize = 20.sp)
            }

            Text(
                text = ach.title,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.labelSmall,
                color = if (ach.isUnlocked) BrandWhite else BrandMuted,
                textAlign = TextAlign.Center,
                maxLines = 1
            )

            Text(
                text = ach.description,
                style = MaterialTheme.typography.labelSmall,
                fontSize = 8.sp,
                color = BrandMuted,
                textAlign = TextAlign.Center,
                lineHeight = 10.sp,
                maxLines = 2
            )

            if (ach.isUnlocked) {
                Box(
                    modifier = Modifier
                        .background(BrandDark, RoundedCornerShape(6.dp))
                        .border(BorderStroke(1.dp, BrandBorder), RoundedCornerShape(6.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        "UNLOCKED",
                        color = BrandWhite,
                        fontWeight = FontWeight.Bold,
                        fontSize = 8.sp,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            } else {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Locked",
                    tint = BrandMuted,
                    modifier = Modifier.size(12.dp)
                )
            }
        }
    }
}

@Composable
fun AchievementUnlockDialog(achievement: Achievement, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        var confettiParticles by remember {
            mutableStateOf(
                List(35) {
                    Confetti(
                        x = Random.nextFloat(),
                        y = 0f,
                        speed = Random.nextFloat() * 0.05f + 0.01f,
                        color = listOf(AccentAmber, BrandGreen, AccentPurple, AccentPink).random()
                    )
                }
            )
        }

        val scaleTransition = remember { Animatable(0.2f) }
        LaunchedEffect(Unit) {
            scaleTransition.animateTo(
                targetValue = 1.0f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        }

        LaunchedEffect(Unit) {
            while (true) {
                delay(30)
                confettiParticles = confettiParticles.map { p ->
                    val newY = if (p.y >= 1.06f) 0f else p.y + p.speed
                    p.copy(y = newY)
                }
            }
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                confettiParticles.forEach { particle ->
                    val posX = particle.x * size.width
                    val posY = particle.y * size.height
                    drawCircle(
                        color = particle.color,
                        radius = 8.dp.toPx(),
                        center = Offset(posX, posY)
                    )
                }
            }

            Card(
                modifier = Modifier
                    .width(300.dp)
                    .scale(scaleTransition.value)
                    .clip(RoundedCornerShape(16.dp))
                    .border(2.dp, AccentAmber, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = BrandCard)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = AccentAmber,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Achievement Unlocked!",
                        style = MaterialTheme.typography.headlineMedium,
                        color = AccentAmber,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = achievement.icon,
                        fontSize = 50.sp,
                        modifier = Modifier.padding(10.dp)
                    )

                    Text(
                        text = achievement.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = BrandWhite,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = achievement.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = BrandMuted,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = onDismiss,
                        colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                        border = BorderStroke(1.dp, BrandBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("achievement_dismiss_btn")
                    ) {
                        Text(
                            "Awesome!",
                            color = BrandWhite,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

annotation class ExperimentalCardApi

data class Confetti(
    val x: Float,
    val y: Float,
    val speed: Float,
    val color: Color
)
