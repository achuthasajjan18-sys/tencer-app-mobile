package com.example.ui.studyMode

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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyModeScreen(
    patternId: String,
    patternName: String,
    initialNoteContent: String,
    onCloseClick: () -> Unit,
    onSaveNote: (String) -> Unit
) {
    var noteText by remember { mutableStateOf(initialNoteContent) }
    var isTimerActive by remember { mutableStateOf(true) }
    var elapsedSeconds by remember { mutableStateOf(0) }

    LaunchedEffect(isTimerActive) {
        while (isTimerActive) {
            delay(1000)
            elapsedSeconds++
        }
    }

    val minutes = elapsedSeconds / 60
    val seconds = elapsedSeconds % 60
    val timeFormatted = String.format("%02d:%02d", minutes, seconds)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "IMMERSIVE STUDY - $patternName",
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandWhite,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = "Distraction-Free Focus",
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onCloseClick) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Exit Study Mode",
                            tint = BrandWhite
                        )
                    }
                },
                actions = {
                    Box(
                        modifier = Modifier
                            .background(BrandCard, RoundedCornerShape(12.dp))
                            .border(1.dp, BrandBorder, RoundedCornerShape(12.dp))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "⏱️ $timeFormatted",
                            color = BrandWhite,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelSmall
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
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            
            // Deep Dive Educational Walkthrough Card (Cognitive Reading Material)
            Card(
                modifier = Modifier
                    .weight(1.3f)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, BrandBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = BrandCard)
            ) {
                Column(
                    modifier = Modifier
                        .padding(20.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "THE RECOGNITION RULE BOOK",
                        style = MaterialTheme.typography.labelSmall,
                        color = AccentAmber,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    Text(
                        text = "How to spot $patternName questions intuitively:",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = BrandWhite
                    )

                    Text(
                        text = if (patternId == "slidingWindow") {
                            "1. **Trigger criteria**: Look for substrings, contiguous subarrays, list sequences, or combinations where the solution requires 'consecutive' elements.\n\n" +
                            "2. **The Optimization goal**: Look for maximum/minimum qualifiers (e.g. 'find the longest contiguous sequence with sum less than K').\n\n" +
                            "3. **State Management**: Keep track of counts/sums/frequencies of elements inside the window. Shrink the window only when constraints are completely breached, and expand otherwise."
                        } else {
                            "1. **Sorted sequence**: Standard array/list inputs are already pre-sorted or you can order them without losing indices mapping.\n\n" +
                            "2. **Two Targets approach**: Finding combinations matching single constraints (e.g., target sum) from both extreme bounds simultaneously.\n\n" +
                            "3. **Convergence rule**: The two pointers converge inward progressively. Each step shrinks space cleanly, ensuring O(N) linear time guarantees."
                        },
                        style = MaterialTheme.typography.bodyLarge,
                        color = BrandMutedLight,
                        lineHeight = 22.sp
                    )
                }
            }

            // Distraction free collapsible Note editor
            Card(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, BrandBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = BrandCard)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Create,
                                contentDescription = null,
                                tint = BrandWhite,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "STUDIOPAD NOTES",
                                style = MaterialTheme.typography.labelSmall,
                                color = BrandWhite,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Button(
                            onClick = { onSaveNote(noteText) },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                            border = BorderStroke(1.dp, BrandBorder),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier
                                .height(28.dp)
                                .testTag("save_note_action_btn")
                        ) {
                            Text(
                                "AutoSave Note",
                                color = BrandWhite,
                                fontSize = 10.sp,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = noteText,
                        onValueChange = {
                            noteText = it
                            onSaveNote(it) // Autosave in background as user type
                        },
                        placeholder = { Text("Write your notes, summaries, or insights here...", color = BrandMuted) },
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f)
                            .testTag("study_mode_note_field"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = BrandDark,
                            unfocusedContainerColor = BrandDark,
                            focusedBorderColor = BrandWhite,
                            unfocusedBorderColor = BrandBorder,
                            focusedTextColor = BrandWhite,
                            unfocusedTextColor = BrandWhite
                        ),
                        textStyle = TextStyle(fontFamily = monoFont, fontSize = 13.sp)
                    )
                }
            }

            // Bottom session control panel
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BrandCard, RoundedCornerShape(12.dp))
                    .border(1.dp, BrandBorder, RoundedCornerShape(12.dp))
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val pulseScale by rememberInfiniteTransition().animateFloat(
                        initialValue = 0.9f,
                        targetValue = 1.1f,
                        animationSpec = infiniteRepeatable(tween(1000, easing = LinearEasing), RepeatMode.Reverse)
                    )
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .scale(pulseScale)
                            .background(if (isTimerActive) BrandGreenDim else BrandMuted, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isTimerActive) "Session Active" else "Session Paused",
                        color = if (isTimerActive) BrandWhite else BrandMuted,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(
                        onClick = { isTimerActive = !isTimerActive },
                        modifier = Modifier
                            .size(36.dp)
                            .background(BrandBorder, CircleShape)
                    ) {
                        Icon(
                            imageVector = if (isTimerActive) Icons.Default.Close else Icons.Default.PlayArrow,
                            contentDescription = "Toggle Timer",
                            tint = BrandWhite,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    Button(
                        onClick = {
                            onSaveNote(noteText)
                            onCloseClick()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                        border = BorderStroke(1.dp, BrandBorder),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .height(36.dp)
                            .testTag("complete_study_session_btn")
                    ) {
                        Text("Complete Session ✅", color = BrandWhite, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}
