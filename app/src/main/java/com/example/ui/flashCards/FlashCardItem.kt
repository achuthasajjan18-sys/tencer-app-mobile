package com.example.ui.flashCards

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.model.Difficulty
import com.example.domain.model.FlashCardModel
import com.example.ui.theme.*

@Composable
fun FlashCardItem(
    card: FlashCardModel,
    isFlipped: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing),
        label = "card_rotation"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(340.dp)
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 14f * density
            }
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = BrandCard),
        border = BorderStroke(1.dp, BrandBorder),
        shape = RoundedCornerShape(20.dp)
    ) {
        if (rotation <= 90f) {
            FrontFace(card)
        } else {
            BackFace(card, modifier = Modifier.graphicsLayer { rotationY = 180f })
        }
    }
}

@Composable
fun FrontFace(card: FlashCardModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Tag Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .background(Color.Transparent, RoundedCornerShape(12.dp))
                    .border(BorderStroke(1.dp, BrandBorder), RoundedCornerShape(12.dp))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(
                    text = card.category.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandWhite,
                    fontWeight = FontWeight.Bold
                )
            }

            val difficultyColor = when (card.difficulty) {
                Difficulty.EASY -> AccentTeal
                Difficulty.MEDIUM -> AccentAmber
                Difficulty.HARD -> Color(0xFFEF4444)
            }

            Box(
                modifier = Modifier
                    .background(difficultyColor.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                    .border(BorderStroke(1.dp, difficultyColor), RoundedCornerShape(12.dp))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(
                    text = card.difficulty.name,
                    style = MaterialTheme.typography.labelSmall,
                    color = difficultyColor,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Title and Subtitles
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 16.dp)
        ) {
            Text(
                text = card.patternName,
                style = MaterialTheme.typography.headlineMedium,
                fontFamily = displayFont,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                color = BrandWhite
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "ALGORITHM PATTERN",
                style = MaterialTheme.typography.labelSmall,
                color = BrandMuted,
                letterSpacing = 1.sp
            )
        }

        // Tap Hint
        Text(
            text = "Tap to reveal pattern guidelines ✦",
            style = MaterialTheme.typography.bodyMedium,
            color = BrandMuted,
            fontSize = 12.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun BackFace(card: FlashCardModel, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.Start
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = card.patternName.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = AccentPurple,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Text(
                text = card.explanation,
                style = MaterialTheme.typography.bodyLarge,
                fontSize = 15.sp,
                lineHeight = 20.sp,
                color = BrandWhite
            )

            Divider(color = BrandBorder, modifier = Modifier.padding(vertical = 8.dp))

            Text(
                text = "RECOGNITION SIGNALS:",
                style = MaterialTheme.typography.labelSmall,
                color = BrandMuted,
                fontWeight = FontWeight.Bold
            )

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                card.recognitionSignals.take(3).forEach { signal ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "• ",
                            color = BrandWhite,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Text(
                            text = signal,
                            style = MaterialTheme.typography.bodyMedium,
                            fontSize = 13.sp,
                            color = BrandMutedLight
                        )
                    }
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "Analogy: ${card.realWorldAnalogy}",
                style = MaterialTheme.typography.bodyMedium,
                color = BrandMuted,
                fontStyle = FontStyle.Italic,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                textAlign = TextAlign.Start
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Classic Match: ",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandMuted,
                    fontSize = 11.sp
                )
                Text(
                    text = card.exampleProblem,
                    style = MaterialTheme.typography.labelSmall,
                    color = AccentBlue,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
