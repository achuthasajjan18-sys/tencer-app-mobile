package com.example.ui.onboarding.pages

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun WelcomePage() {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        visible = true
    }

    val alpha1 by animateFloatAsState(targetValue = if (visible) 1f else 0f, animationSpec = tween(600, delayMillis = 100))
    val alpha2 by animateFloatAsState(targetValue = if (visible) 1f else 0f, animationSpec = tween(600, delayMillis = 300))
    val alpha3 by animateFloatAsState(targetValue = if (visible) 1f else 0f, animationSpec = tween(600, delayMillis = 500))

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFF132F23), BrandDark),
                    radius = 2000f
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "TENSOR TRACE",
                style = MaterialTheme.typography.labelSmall,
                color = BrandWhite,
                fontWeight = FontWeight.Bold,
                letterSpacing = 6.sp,
                modifier = Modifier.graphicsLayer { this.alpha = alpha1 }
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "✦  ✦  ✦",
                fontSize = 24.sp,
                color = AccentAmber,
                modifier = Modifier.graphicsLayer { this.alpha = alpha1 }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "From Confusion\nto Clarity.",
                style = MaterialTheme.typography.displayLarge,
                textAlign = TextAlign.Center,
                fontFamily = displayFont,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.graphicsLayer { this.alpha = alpha2 }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "The DSA platform that teaches\nthe why — not just the answer.",
                style = MaterialTheme.typography.bodyLarge,
                color = BrandMutedLight,
                textAlign = TextAlign.Center,
                modifier = Modifier.graphicsLayer { this.alpha = alpha3 }
            )
        }
    }
}

@Composable
fun AnimationFeaturePage() {
    val infiniteTransition = rememberInfiniteTransition()
    val pointerIndex by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandDark)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Mini animation preview card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            colors = CardDefaults.cardColors(containerColor = BrandCard),
            border = androidx.compose.foundation.BorderStroke(1.dp, BrandBorder),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceAround,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "SLIDING WINDOW SUM",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandMutedLight,
                    letterSpacing = 2.sp
                )

                // Render array indices
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val array = listOf(2, 7, 11, 15)
                    array.forEachIndexed { i, num ->
                        val leftActive = i == pointerIndex.toInt()
                        val rightActive = i == (pointerIndex.toInt() + 1)
                        val inWindow = i >= pointerIndex.toInt() && i <= (pointerIndex.toInt() + 1)

                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(
                                    if (inWindow) BrandGreenSubtle else BrandCard,
                                    RoundedCornerShape(8.dp)
                                )
                                .border(
                                    width = 1.dp,
                                    color = when {
                                        leftActive -> BrandGreen
                                        rightActive -> AccentAmber
                                        else -> BrandBorder
                                    },
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = num.toString(),
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (inWindow) BrandWhite else BrandMuted
                            )
                        }
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(8.dp).background(BrandGreen, CircleShape))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Left", style = MaterialTheme.typography.labelSmall)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(8.dp).background(AccentAmber, CircleShape))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Right", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "🎬",
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Watch Algorithms\nCome Alive",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
            fontFamily = displayFont
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Step-by-step visual walkthroughs of every DSA pattern. See the pointers move. Watch the logic unfold dynamically.",
            style = MaterialTheme.typography.bodyMedium,
            color = BrandMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

@Composable
fun FlashCardFeaturePage() {
    var isFlipped by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(2000)
            isFlipped = !isFlipped
        }
    }

    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandDark)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Stacked cards preview
        Box(
            modifier = Modifier
                .width(280.dp)
                .height(180.dp)
        ) {
            // Background card offset
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        translationY = 12f
                        scaleX = 0.93f
                        scaleY = 0.93f
                    },
                colors = CardDefaults.cardColors(containerColor = BrandCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, BrandBorder),
                shape = RoundedCornerShape(16.dp)
            ) {}

            // Sliding flipped card
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        rotationY = rotation
                        cameraDistance = 12f * density
                    },
                colors = CardDefaults.cardColors(containerColor = BrandCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, BrandBorder),
                shape = RoundedCornerShape(16.dp)
            ) {
                if (rotation <= 90f) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "SLIDING WINDOW",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = BrandWhite,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Arrays · Medium",
                            style = MaterialTheme.typography.labelSmall,
                            color = AccentPurple
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Tap to flip →",
                            style = MaterialTheme.typography.bodyMedium,
                            color = BrandMuted
                        )
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                            .graphicsLayer { rotationY = 180f },
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "A dynamic window boundaries to track continuous subsections under strict targets.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = BrandMutedLight,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Example: Max Subarray sum",
                            style = MaterialTheme.typography.labelSmall,
                            color = AccentTeal
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "🃏",
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Master Patterns,\nNot Just Problems",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
            fontFamily = displayFont
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "54 pattern flashcards optimized with spaced repetition prompts. Learn once, recognize and resolve everywhere.",
            style = MaterialTheme.typography.bodyMedium,
            color = BrandMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

@Composable
fun StreakFeaturePage() {
    var animatedStart by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        animatedStart = true
    }

    val streakCount by animateIntAsState(
        targetValue = if (animatedStart) 7 else 0,
        animationSpec = tween(1200)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandDark)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Heatmap + fire badge
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(containerColor = BrandCard),
            border = androidx.compose.foundation.BorderStroke(1.dp, BrandBorder),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Streak",
                        tint = AccentOrange,
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "$streakCount",
                        style = MaterialTheme.typography.displayLarge,
                        fontFamily = displayFont,
                        fontWeight = FontWeight.Bold,
                        color = BrandWhite
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Days Study",
                        style = MaterialTheme.typography.bodyLarge,
                        color = BrandMutedLight
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 4x7 grid mockup of heatmap
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    val activeCols = listOf(
                        listOf(true, true, true, true),
                        listOf(true, false, true, true),
                        listOf(true, true, false, true),
                        listOf(true, true, true, false),
                        listOf(false, true, true, true),
                        listOf(true, true, true, true)
                    )

                    activeCols.forEachIndexed { colIndex, days ->
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            days.forEachIndexed { dayIndex, active ->
                                val alphaVal by animateFloatAsState(
                                    targetValue = if (animatedStart && active) 1f else 0.1f,
                                    animationSpec = tween(300, delayMillis = (colIndex * 4 + dayIndex) * 50)
                                )

                                Box(
                                    modifier = Modifier
                                        .size(20.dp)
                                        .background(
                                            if (active) BrandGreenDim.copy(alpha = alphaVal) else BrandBorder,
                                            RoundedCornerShape(4.dp)
                                        )
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "🔥",
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Build the Habit.\nOwn the Pattern.",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
            fontFamily = displayFont
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Daily streaks keep you consistent. Streak calendar tracks and maps your persistent study habits every single day.",
            style = MaterialTheme.typography.bodyMedium,
            color = BrandMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

@Composable
fun GetStartedPage(onGetStarted: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition()
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.98f,
        targetValue = 1.02f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandDark)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "✦",
            fontSize = 48.sp,
            color = AccentAmber
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "You're Ready.",
            style = MaterialTheme.typography.displayLarge,
            fontFamily = displayFont,
            fontWeight = FontWeight.Bold,
            color = BrandWhite
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Start your DSA journey today.\nYour first streak begins now.",
            style = MaterialTheme.typography.bodyLarge,
            color = BrandMutedLight,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = onGetStarted,
            modifier = Modifier
                .fillMaxWidth()
                .scale(pulseScale)
                .height(56.dp)
                .padding(horizontal = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrandGreen),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Begin Your Journey",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.Default.ArrowForward,
                    contentDescription = null,
                    tint = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Free forever. No paywall.",
            style = MaterialTheme.typography.labelSmall,
            color = BrandMuted,
            textAlign = TextAlign.Center
        )
    }
}
