package com.example.ui.animationViewer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimationViewerScreen(
    navController: NavController,
    viewModel: AnimationViewerViewModel
) {
    val uiState by viewModel.listUiState.collectAsStateWithLifecycle()
    val categories = listOf("All", "Arrays", "Graphs")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "ALGORITHM PLAYER",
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
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            
            // Subtitle
            Text(
                text = "VISUAL FLOWS",
                style = MaterialTheme.typography.labelSmall,
                color = BrandWhite,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp
            )

            // Search Bar
            TextField(
                value = uiState.searchQuery,
                onValueChange = { viewModel.updateSearchQuery(it) },
                placeholder = { Text("Search by pattern or name...", color = BrandMuted) },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = BrandMuted) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .testTag("search_field"),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = BrandCard,
                    unfocusedContainerColor = BrandCard,
                    focusedTextColor = BrandWhite,
                    unfocusedTextColor = BrandWhite,
                    cursorColor = BrandWhite,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                singleLine = true
            )

            // Filtering Chips Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                categories.forEach { category ->
                    val isSelected = uiState.selectedCategory == category
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.selectCategory(category) },
                        label = { Text(category) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BrandDark,
                            selectedLabelColor = AccentAmber,
                            containerColor = BrandCard,
                            labelColor = BrandMuted
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            selectedBorderColor = AccentAmber,
                            borderColor = BrandBorder
                        )
                    )
                }
            }

            // Grid items
            if (uiState.patterns.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🎬", fontSize = 48.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "No flows found matching parameters",
                            color = BrandMuted,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    items(uiState.patterns) { pattern ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(170.dp)
                                .clickable {
                                    navController.navigate("animationDetail/${pattern.id}")
                                },
                            colors = CardDefaults.cardColors(containerColor = BrandCard),
                            border = BorderStroke(1.dp, BrandBorder),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.SpaceBetween,
                                horizontalAlignment = Alignment.Start
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .background(
                                                color = if (pattern.category.equals("arrays", true)) AccentBlue.copy(alpha = 0.15f) else AccentPurple.copy(alpha = 0.15f),
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .border(
                                                width = 1.dp,
                                                color = if (pattern.category.equals("arrays", true)) AccentBlue else AccentPurple,
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = pattern.category.uppercase(),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (pattern.category.equals("arrays", true)) AccentBlue else AccentPurple,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    // Play Button in BrandGreen
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .background(BrandGreen, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.PlayArrow,
                                            contentDescription = "Watch flow",
                                            tint = Color.Black,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }

                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = pattern.name,
                                        style = MaterialTheme.typography.headlineMedium,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        color = BrandWhite
                                    )
                                    Text(
                                        text = pattern.description,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontSize = 11.sp,
                                        maxLines = 2,
                                        color = BrandMuted,
                                        lineHeight = 14.sp
                                    )
                                }

                                Text(
                                    text = "~${pattern.durationSeconds} sec walkthrough",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BrandMutedLight,
                                    fontSize = 10.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
