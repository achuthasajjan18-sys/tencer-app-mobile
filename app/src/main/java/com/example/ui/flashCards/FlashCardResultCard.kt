package com.example.ui.flashCards

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun FlashCardResultCard(
    masteredCount: Int,
    skippedCount: Int,
    onRestart: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = BrandCard),
        border = BorderStroke(1.dp, BrandBorder),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Session Completed",
                tint = BrandGreenDim,
                modifier = Modifier.size(72.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Session Completed!",
                style = MaterialTheme.typography.headlineMedium,
                fontFamily = displayFont,
                fontWeight = FontWeight.ExtraBold,
                color = BrandWhite,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "You have reviewed all standard patterns in the active deck.",
                style = MaterialTheme.typography.bodyMedium,
                color = BrandMuted,
                textAlign = TextAlign.Center,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Scores Rows
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$masteredCount",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandWhite,
                        fontFamily = displayFont
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Mastered",
                        style = MaterialTheme.typography.labelSmall,
                        color = BrandWhite
                    )
                }

                Divider(
                    color = BrandBorder,
                    modifier = Modifier
                        .height(48.dp)
                        .width(1.dp)
                )

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$skippedCount",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = AccentAmber,
                        fontFamily = displayFont
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Skipped",
                        style = MaterialTheme.typography.labelSmall,
                        color = BrandWhite
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = onRestart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                border = BorderStroke(1.dp, BrandBorder),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        tint = BrandWhite
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Restart Deck Progress",
                        fontWeight = FontWeight.Normal,
                        color = BrandWhite
                    )
                }
            }
        }
    }
}
