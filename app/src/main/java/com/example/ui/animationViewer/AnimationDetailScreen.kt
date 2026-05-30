package com.example.ui.animationViewer

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.domain.model.AnimationType
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimationDetailScreen(
    patternId: String?,
    navController: NavController,
    viewModel: AnimationViewerViewModel
) {
    LaunchedEffect(patternId) {
        if (patternId != null) {
            viewModel.loadPattern(patternId)
        }
    }

    val uiState by viewModel.detailUiState.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = uiState.pattern?.name ?: "Visualize",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = BrandWhite
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Return home",
                            tint = BrandWhite
                        )
                    }
                },
                actions = {
                    uiState.pattern?.let { pattern ->
                        IconButton(
                            onClick = {
                                navController.navigate("studyMode/${pattern.id}/${pattern.name}")
                            },
                            modifier = Modifier.testTag("study_mode_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayArrow, // representing fullscreen player launcher
                                contentDescription = "Launch Study Mode",
                                tint = BrandWhite
                            )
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
        uiState.pattern?.let { pattern ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(scrollState)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                
                // Visualizer Section
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp),
                    colors = CardDefaults.cardColors(containerColor = BrandCard),
                    border = BorderStroke(1.dp, BrandBorder),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        when (pattern.animationType) {
                            AnimationType.ARRAY_CANVAS -> {
                                // Draw either Sliding Window array or Two Pointers array
                                val array = if (pattern.id == "slidingWindow") {
                                    listOf(2, 5, 7, 4, 9, 1, 3, 15, 2, 8)
                                } else {
                                    listOf(2, 3, 5, 7, 9, 11, 12, 15, 20)
                                }

                                val currentFrameObj = pattern.frames[uiState.currentFrame]
                                ArrayVisualizationCanvas(
                                    array = array,
                                    leftPointer = currentFrameObj.leftPointer,
                                    rightPointer = currentFrameObj.rightPointer,
                                    highlightedIndices = currentFrameObj.highlightedIndices
                                )
                            }
                            AnimationType.LOTTIE_TREE, AnimationType.LOTTIE_GRAPH -> {
                                val currentFrameObj = pattern.frames[uiState.currentFrame]
                                val activeNode = (currentFrameObj.variables["Current"]?.toString() ?: "None").toIntOrNull() ?: -1
                                val queueStr = currentFrameObj.variables["Queue"]?.toString() ?: "[]"
                                
                                BFSGraphVisualization(
                                    activeNode = activeNode,
                                    queueStr = queueStr
                                )
                            }
                        }
                    }
                }

                // Variable States row
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "VARIABLES STATE",
                        style = MaterialTheme.typography.labelSmall,
                        color = BrandMuted,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (uiState.currentVariables.isEmpty()) {
                            Text("No variable updates.", color = BrandMuted, style = MaterialTheme.typography.bodyMedium)
                        } else {
                            uiState.currentVariables.forEach { (name, value) ->
                                VariableChip(name = name, value = value.toString())
                            }
                        }
                    }
                }

                // Control head sliders and counters
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Frame ${uiState.currentFrame + 1} of ${uiState.totalFrames}",
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandMutedLight,
                            fontWeight = FontWeight.Bold
                        )

                        // Playback Speed Toggle
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            listOf(0.5f, 1f, 2f).forEach { runSpeed ->
                                val active = uiState.speed == runSpeed
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (active) BrandDark else BrandCard)
                                        .border(
                                            width = 1.dp,
                                            color = if (active) AccentAmber else BrandBorder,
                                            shape = RoundedCornerShape(8.dp)
                                        )
                                        .clickable { viewModel.setSpeed(runSpeed) }
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = "${runSpeed}x",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (active) AccentAmber else BrandMuted,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    // Slider Playhead
                    Slider(
                        value = uiState.currentFrame.toFloat(),
                        onValueChange = { viewModel.seekToFrame(it.toInt()) },
                        valueRange = 0f..((uiState.totalFrames - 1).coerceAtLeast(0)).toFloat(),
                        colors = SliderDefaults.colors(
                            thumbColor = AccentAmber,
                            activeTrackColor = AccentAmber.copy(alpha = 0.5f),
                            inactiveTrackColor = BrandBorder
                        ),
                        modifier = Modifier.fillMaxWidth().testTag("player_timeline_slider")
                    )

                    // Navigation Controls Bar
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Skip Previous
                        IconButton(onClick = { viewModel.skipToBegin() }) {
                            Icon(Icons.Default.Refresh, contentDescription = "Begin", tint = BrandWhite)
                        }

                        // Step Backward
                        IconButton(onClick = { viewModel.stepBackward() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Step backward", tint = BrandWhite)
                        }

                        // Play/Pause Action
                        FloatingActionButton(
                            onClick = { viewModel.togglePlayback() },
                            containerColor = BrandGreen,
                            contentColor = Color.Black,
                            shape = CircleShape,
                            modifier = Modifier.size(54.dp).testTag("play_pause_fab")
                        ) {
                            Icon(
                                imageVector = if (uiState.isPlaying) Icons.Default.Close else Icons.Default.PlayArrow,
                                contentDescription = if (uiState.isPlaying) "Pause" else "Play",
                                modifier = Modifier.size(28.dp),
                                tint = Color.Black
                            )
                        }

                        // Step Forward
                        IconButton(onClick = { viewModel.stepForward() }) {
                            Icon(Icons.Default.ArrowForward, contentDescription = "Step forward", tint = BrandWhite)
                        }

                        // Skip Next
                        IconButton(onClick = { viewModel.skipToEnd() }) {
                            Icon(Icons.Default.Check, contentDescription = "End", tint = BrandWhite)
                        }
                    }
                }

                // Frame Description Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = BrandCard),
                    border = BorderStroke(1.dp, BrandBorder),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = AccentBlue,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "COGNITIVE EXPLANATION",
                                style = MaterialTheme.typography.labelSmall,
                                color = AccentBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Text(
                            text = uiState.frameDescription,
                            style = MaterialTheme.typography.bodyLarge,
                            fontSize = 15.sp,
                            lineHeight = 22.sp,
                            color = BrandWhite
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun VariableChip(name: String, value: String) {
    Row(
        modifier = Modifier
            .background(BrandCard, RoundedCornerShape(8.dp))
            .border(1.dp, BrandBorder, RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(name, style = MaterialTheme.typography.labelSmall, color = BrandMuted, fontSize = 12.sp)
        Text(" = ", color = BrandMuted, style = MaterialTheme.typography.labelSmall)
        Text(value, style = MaterialTheme.typography.labelSmall, color = BrandWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ArrayVisualizationCanvas(
    array: List<Int>,
    leftPointer: Int,
    rightPointer: Int,
    highlightedIndices: List<Int>
) {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
    ) {
        val count = array.size
        val cellSpacing = 8f
        val totalSpacing = cellSpacing * (count - 1)
        val availableWidth = size.width - totalSpacing
        val cellSizeWidth = availableWidth / count
        val cellSizeHeight = 120f
        val topY = (size.height - cellSizeHeight) / 2f

        array.forEachIndexed { index, value ->
            val startX = index * (cellSizeWidth + cellSpacing)
            
            // Background highlighting
            val inHighlight = index in highlightedIndices
            val borderClr = when {
                index == leftPointer -> BrandGreen
                index == rightPointer -> AccentAmber
                else -> BrandBorder
            }

            val fillClr = when {
                index == leftPointer -> BrandGreenSubtle
                index == rightPointer -> AccentAmber.copy(alpha = 0.15f)
                inHighlight -> BrandGreenSubtle
                else -> BrandCard
            }

            // Draw box
            drawRoundRect(
                color = fillClr,
                topLeft = Offset(startX, topY),
                size = androidx.compose.ui.geometry.Size(cellSizeWidth, cellSizeHeight),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(12f)
            )

            drawRoundRect(
                color = borderClr,
                topLeft = Offset(startX, topY),
                size = androidx.compose.ui.geometry.Size(cellSizeWidth, cellSizeHeight),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(12f),
                style = Stroke(width = 3f)
            )

            // Draw index arrows on top of canvas cell
            if (index == leftPointer) {
                val arrowPath = Path().apply {
                    moveTo(startX + cellSizeWidth / 2f, topY - 14f)
                    lineTo(startX + cellSizeWidth / 2f - 10f, topY - 26f)
                    lineTo(startX + cellSizeWidth / 2f + 10f, topY - 26f)
                    close()
                }
                drawPath(arrowPath, color = BrandGreen)
            }

            if (index == rightPointer) {
                val arrowPath = Path().apply {
                    moveTo(startX + cellSizeWidth / 2f, topY - 14f)
                    lineTo(startX + cellSizeWidth / 2f - 10f, topY - 26f)
                    lineTo(startX + cellSizeWidth / 2f + 10f, topY - 26f)
                    close()
                }
                drawPath(arrowPath, color = AccentAmber)
            }

            // Draw array value using native text rendering for perfect alignment
            val paint = android.graphics.Paint().apply {
                color = android.graphics.Color.WHITE
                textSize = 34f
                isAntiAlias = true
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                textAlign = android.graphics.Paint.Align.CENTER
            }

            val textY = topY + cellSizeHeight / 2f + (paint.textSize / 3f)
            drawContext.canvas.nativeCanvas.drawText(
                value.toString(),
                startX + cellSizeWidth / 2f,
                textY,
                paint
            )
        }
    }
}

@Composable
fun BFSGraphVisualization(
    activeNode: Int,
    queueStr: String
) {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {
        val rootX = size.width / 2f
        val rootY = 40f
        
        val leftX = size.width / 3f
        val rightX = (size.width * 2f) / 3f
        val layer2Y = 110f

        val leftLeftX = size.width / 6f
        val leftRightX = size.width / 2.3f
        val rightRightX = (size.width * 5f) / 6f
        val layer3Y = 175f

        // Let's model a graph structured list
        val nodes = listOf(
            Triple(1, rootX, rootY),
            Triple(2, leftX, layer2Y),
            Triple(3, rightX, layer2Y),
            Triple(4, leftLeftX, layer3Y),
            Triple(5, leftRightX, layer3Y),
            Triple(6, rightRightX, layer3Y)
        )

        // Draw node links
        // Link 1 -> 2
        drawLine(BrandBorder, Offset(rootX, rootY), Offset(leftX, layer2Y), strokeWidth = 3f)
        // Link 1 -> 3
        drawLine(BrandBorder, Offset(rootX, rootY), Offset(rightX, layer2Y), strokeWidth = 3f)
        // Link 2 -> 4
        drawLine(BrandBorder, Offset(leftX, layer2Y), Offset(leftLeftX, layer3Y), strokeWidth = 3f)
        // Link 2 -> 5
        drawLine(BrandBorder, Offset(leftX, layer2Y), Offset(leftRightX, layer3Y), strokeWidth = 3f)
        // Link 3 -> 6
        drawLine(BrandBorder, Offset(rightX, layer2Y), Offset(rightRightX, layer3Y), strokeWidth = 3f)

        // Draw nodes themselves with highlights
        nodes.forEach { (id, x, y) ->
            val isActive = id == activeNode
            val isCurrentInQueue = queueStr.contains(id.toString())

            val fillNodeCol = when {
                isActive -> BrandGreen
                isCurrentInQueue -> AccentAmber
                else -> BrandCard
            }

            val strokeNodeCol = when {
                isActive -> BrandGreenDim
                isCurrentInQueue -> AccentAmber
                else -> BrandBorder
            }

            drawCircle(
                color = fillNodeCol,
                radius = 24f,
                center = Offset(x, y)
            )

            drawCircle(
                color = strokeNodeCol,
                radius = 24f,
                center = Offset(x, y),
                style = Stroke(width = 3f)
            )

            // Draw text
            val paint = android.graphics.Paint().apply {
                color = if (isActive || isCurrentInQueue) android.graphics.Color.BLACK else android.graphics.Color.WHITE
                textSize = 28f
                isAntiAlias = true
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                textAlign = android.graphics.Paint.Align.CENTER
            }
            drawContext.canvas.nativeCanvas.drawText(
                id.toString(),
                x,
                y + 10f,
                paint
            )
        }
    }
}
