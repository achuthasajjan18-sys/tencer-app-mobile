package com.example.ui.streaks

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.mock.StreakDay
import com.example.ui.theme.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun StreakCalendarHeatmap(
    calendarData: List<StreakDay>,
    modifier: Modifier = Modifier
) {
    val today = LocalDate.now()
    val currentMonthLabel = today.format(DateTimeFormatter.ofPattern("MMMM yyyy"))

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = BrandCard),
        border = androidx.compose.foundation.BorderStroke(1.dp, BrandBorder),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "STUDY HISTORY",
                style = MaterialTheme.typography.labelSmall,
                color = BrandMuted,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = currentMonthLabel,
                style = MaterialTheme.typography.headlineMedium,
                color = BrandWhite,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 30 Days grid layout
            LazyVerticalGrid(
                columns = GridCells.Fixed(7),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                itemsIndexed(calendarData) { index, item ->
                    val isToday = item.date.isEqual(today)
                    
                    Box(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(4.dp))
                            .background(
                                if (item.studied) BrandGreenDim else BrandBorder.copy(alpha = 0.3f)
                            )
                            .border(
                                width = if (isToday) 2.dp else 1.dp,
                                color = if (isToday) AccentAmber else BrandBorder,
                                shape = RoundedCornerShape(4.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${item.date.dayOfMonth}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (item.studied) BrandWhite else BrandMutedLight,
                            fontWeight = if (isToday) FontWeight.ExtraBold else FontWeight.Normal
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Less",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandMuted
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.size(12.dp).background(BrandBorder.copy(alpha = 0.3f), RoundedCornerShape(2.dp)))
                    Box(modifier = Modifier.size(12.dp).background(BrandGreenDim.copy(alpha = 0.6f), RoundedCornerShape(2.dp)))
                    Box(modifier = Modifier.size(12.dp).background(BrandGreenDim, RoundedCornerShape(2.dp)))
                }
                Text(
                    text = "More",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandMuted
                )
            }
        }
    }
}
