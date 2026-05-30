package com.example.ui.flashCards

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.ui.notes.NoteEditorSheet
import com.example.ui.notes.NotesViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashCardScreen(
    navController: NavController,
    viewModel: FlashCardViewModel,
    notesViewModel: NotesViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showNotesSheet by remember { mutableStateOf(false) }
    var currentNoteText by remember { mutableStateOf("") }

    val activeCard = uiState.currentCard
    val activeNoteFlow = remember(activeCard) {
        activeCard?.let { notesViewModel.getNoteForPatternFlow(it.id) }
    }
    val activeNote by activeNoteFlow?.collectAsState(initial = null) ?: remember { mutableStateOf(null) }

    LaunchedEffect(activeNote) {
        currentNoteText = activeNote?.content ?: ""
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (uiState.isRevisionMode) "REVISION SESSION" else "FLASHCARDS",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (uiState.isRevisionMode) AccentAmber else BrandWhite,
                        letterSpacing = 1.sp
                    )
                },
                actions = {
                    if (uiState.isRevisionMode) {
                        IconButton(onClick = { viewModel.exitRevisionSession() }) {
                            Icon(Icons.Default.ExitToApp, contentDescription = "Exit Revision", tint = Color.Red)
                        }
                    } else {
                        TextButton(onClick = { viewModel.resetDeck() }) {
                            Text("Reset", color = BrandWhite, fontWeight = FontWeight.Bold)
                        }
                    }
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
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            
            if (uiState.dueCount > 0 && !uiState.isRevisionMode) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { viewModel.startRevisionSession() }
                        .border(1.dp, AccentAmber, RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = BrandCard)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = AccentAmber)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                "Spaced Repetition Due",
                                fontWeight = FontWeight.Bold,
                                color = AccentAmber,
                                style = MaterialTheme.typography.labelSmall
                            )
                            Text(
                                "You have ${uiState.dueCount} cards ready for review!",
                                color = BrandWhite,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            "Revise →",
                            color = AccentAmber,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            } else if (uiState.isRevisionMode) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .border(1.dp, BrandBorder, RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = BrandCard)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = AccentAmber)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            "Revision Mode (Due queue filter activated)",
                            color = BrandWhite,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (activeCard != null) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val totalCards = uiState.cards.size
                    val masteredRatio = if (totalCards > 0) uiState.masteredCount.toFloat() / totalCards else 0f

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${uiState.masteredCount} / $totalCards patterns mastered",
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandMuted,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${(masteredRatio * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandWhite,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    LinearProgressIndicator(
                        progress = { masteredRatio },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp),
                        color = BrandGreenDim,
                        trackColor = BrandBorder,
                        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    val remainingCount = uiState.cards.size - uiState.currentIndex
                    val nextCards = uiState.cards.drop(uiState.currentIndex)

                    nextCards.take(2).reversed().forEachIndexed { index, card ->
                        val isTopCard = index == (nextCards.take(2).size - 1)
                        val animOffset by animateDpAsState(
                            targetValue = if (isTopCard) 0.dp else 12.dp,
                            label = "stack_offset"
                        )
                        val animScale by animateFloatAsState(
                            targetValue = if (isTopCard) 1f else 0.95f,
                            label = "stack_scale"
                        )

                        FlashCardItem(
                            card = card,
                            isFlipped = if (isTopCard) uiState.isFlipped else false,
                            onClick = { if (isTopCard) viewModel.flipCard() },
                            modifier = Modifier
                                .graphicsLayer {
                                    scaleX = animScale
                                    scaleY = animScale
                                    translationY = animOffset.toPx()
                                }
                                .padding(horizontal = 8.dp)
                                .testTag("card_element_${card.id}")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (currentNoteText.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(BrandCard)
                            .border(1.dp, BrandBorder, RoundedCornerShape(8.dp))
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                            .clickable { showNotesSheet = true }
                    ) {
                        Column {
                            Text(
                                "Your Note Insight:",
                                fontWeight = FontWeight.Bold,
                                color = BrandWhite,
                                style = MaterialTheme.typography.labelSmall
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = currentNoteText,
                                color = BrandMutedLight,
                                style = MaterialTheme.typography.bodyMedium,
                                maxLines = 1,
                                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                OutlinedButton(
                    onClick = { showNotesSheet = true },
                    border = BorderStroke(1.dp, BrandBorder),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = BrandWhite),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("fc_add_note_btn")
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, tint = BrandWhite)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        if (currentNoteText.isNotEmpty()) "Edit Attached Note" else "Add Pattern Note",
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = { viewModel.skipCard() },
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("skip_btn"),
                        border = BorderStroke(1.dp, BrandBorder),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = BrandMuted)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Close, contentDescription = "Skip pattern")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Skip", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        }
                    }

                    Button(
                        onClick = { viewModel.markMastered() },
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("mastered_btn"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BrandGreen,
                            contentColor = MaterialTheme.colorScheme.background
                        )
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Check, contentDescription = "Mark mastered")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Mastered", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.Black)
                        }
                    }
                }

            } else {
                FlashCardResultCard(
                    masteredCount = uiState.masteredCount,
                    skippedCount = uiState.skippedCount,
                    onRestart = { viewModel.resetDeck() },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }

        if (showNotesSheet && activeCard != null) {
            NoteEditorSheet(
                patternId = activeCard.id,
                patternName = activeCard.patternName,
                initialContent = currentNoteText,
                onDismiss = { showNotesSheet = false },
                onSave = { updatedText ->
                    notesViewModel.saveNote(activeCard.id, activeCard.patternName, updatedText)
                }
            )
        }
    }
}
