package com.example.ui.doubt

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Environment
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import coil.compose.AsyncImage
import com.example.ui.theme.*
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoubtScreen(
    navController: Any,
    viewModel: DoubtViewModel
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Ask", "By Pattern", "OCR", "History")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Doubt Agent",
                        style = MaterialTheme.typography.headlineMedium,
                        color = BrandWhite
                    )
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
        ) {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = BrandCard,
                contentColor = AccentAmber,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = AccentAmber
                    )
                },
                modifier = Modifier.border(width = 1.dp, color = BrandBorder)
            ) {
                tabs.forEachIndexed { index, label ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                text = label,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (selectedTab == index) AccentAmber else BrandMuted,
                                modifier = Modifier.testTag("doubt_tab_$index")
                            )
                        }
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
            ) {
                when (selectedTab) {
                    0 -> AskDoubtPage(viewModel)
                    1 -> DoubtByPatternPage(viewModel)
                    2 -> OcrDoubtPage(viewModel) { selectedTab = 0 }
                    3 -> DoubtHistoryPage(viewModel) { question ->
                        viewModel.sendMessage(question)
                        selectedTab = 0
                    }
                }
            }
        }
    }
}

@Composable
fun AskDoubtPage(viewModel: DoubtViewModel) {
    val messages by viewModel.messages.collectAsState()
    val isTyping by viewModel.isTyping.collectAsState()
    val activeBanner by viewModel.proactiveBanner.collectAsState()

    var textInput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (activeBanner.isNotEmpty()) {
            ProactiveDoubtBanner(text = activeBanner, onDismiss = { viewModel.dismissBanner() })
            Spacer(modifier = Modifier.height(12.dp))
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            reverseLayout = false,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { msg ->
                DoubtMessageBubble(msg)
            }
            if (isTyping) {
                item {
                    DoubtTypingIndicator()
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(BrandCard, RoundedCornerShape(24.dp))
                .border(1.dp, BrandBorder, RoundedCornerShape(24.dp))
                .padding(horizontal = 16.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = textInput,
                onValueChange = { textInput = it },
                placeholder = { Text("Ask about any DSA pattern...", color = BrandMuted) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = BrandWhite,
                    unfocusedTextColor = BrandWhite
                ),
                modifier = Modifier
                    .weight(1f)
                    .testTag("doubt_chat_input")
            )

            IconButton(
                onClick = {
                    if (textInput.isNotBlank()) {
                        viewModel.sendMessage(textInput)
                        textInput = ""
                    }
                },
                modifier = Modifier
                    .size(40.dp)
                    .background(AccentAmber, CircleShape)
                    .testTag("doubt_chat_send_btn")
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Send Ask",
                    tint = Color.Black,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun ProactiveDoubtBanner(text: String, onDismiss: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, BrandBorder, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = BrandCard)
    ) {
        Row(
            modifier = Modifier
                .background(BrandCard)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = null,
                tint = AccentAmber,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Proactive Insights",
                    fontWeight = FontWeight.Bold,
                    color = AccentAmber,
                    style = MaterialTheme.typography.labelSmall
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = text,
                    color = BrandWhite,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Spacer(modifier = Modifier.width(6.dp))
            IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Dismiss Banner",
                    tint = BrandMuted,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun DoubtMessageBubble(msg: DoubtMessage) {
    val isUser = msg.sender == "User"
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Column(
            horizontalAlignment = if (isUser) Alignment.End else Alignment.Start,
            modifier = Modifier.fillMaxWidth(0.85f)
        ) {
            Box(
                modifier = Modifier
                    .clip(
                        RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (isUser) 16.dp else 2.dp,
                            bottomEnd = if (isUser) 2.dp else 16.dp
                        )
                    )
                    .background(if (isUser) BrandCard else BrandDark)
                    .border(
                        width = 1.dp,
                        color = BrandBorder,
                        shape = RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (isUser) 16.dp else 2.dp,
                            bottomEnd = if (isUser) 2.dp else 16.dp
                        )
                    )
                    .padding(14.dp)
            ) {
                Text(
                    text = msg.text,
                    color = BrandWhite,
                    style = MaterialTheme.typography.bodyLarge,
                    lineHeight = 22.sp
                )
            }
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = if (isUser) "You" else "AI Tutor",
                color = BrandMuted,
                style = MaterialTheme.typography.labelSmall,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
fun DoubtTypingIndicator() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.Start
    ) {
        Column(modifier = Modifier.fillMaxWidth(0.5f)) {
            Box(
                modifier = Modifier
                    .background(BrandCard, RoundedCornerShape(12.dp))
                    .border(1.dp, BrandBorder, RoundedCornerShape(12.dp))
                    .padding(14.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val infiniteTransition = rememberInfiniteTransition()
                    listOf(0, 150, 300).forEach { delay ->
                        val scale by infiniteTransition.animateFloat(
                            initialValue = 0.5f,
                            targetValue = 1.1f,
                            animationSpec = infiniteRepeatable(
                                animation = tween(600, delayMillis = delay),
                                repeatMode = RepeatMode.Reverse
                            )
                        )
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .scale(scale)
                                .background(AccentAmber, CircleShape)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DoubtByPatternPage(viewModel: DoubtViewModel) {
    val predefinedDoubts = listOf(
        PatternDoubtItem("Sliding Window", "When does the window shrink?", "In a variable-size sliding window, shrink the window immediately when the constraint is violated (e.g., active sum > K). Shrink step-by-step from the left, updating constraints until the criteria becomes valid again."),
        PatternDoubtItem("Sliding Window", "Fixed vs variable size?", "Use a fixed-size window when the problem names a specific length (e.g., subarray of size 3). Use variable-size when the problem tells you to maximize/minimize length under a constraint (e.g., sum <= S)."),
        PatternDoubtItem("Two Pointers", "Sorted array required?", "Not strictly, but sorting standardizes direction. Moving pointers outward-in only saves complexity if the sorted values allow you to decide which pointer to move."),
        PatternDoubtItem("BFS Traversal", "Why does BFS find shortest path?", "BFS explores level-by-level outwards. The first time you reach your target node, you've guaranteed to use the minimal edges possible, avoiding waste."),
        PatternDoubtItem("DFS Traversal", "Cycle detection in graphs?", "Use tri-color node states (unvisited=0, visiting=1, visited=2). If you transition to a neighbor that is currently 'visiting', a back-edge exists, which confirms a cycle.")
    )

    var searchBy by remember { mutableStateOf("") }
    var expandedIndex by remember { mutableStateOf(-1) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = searchBy,
            onValueChange = { searchBy = it },
            placeholder = { Text("Search pattern questions...", color = BrandMuted) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = BrandMuted) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("pattern_doubt_search"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = BrandCard,
                unfocusedContainerColor = BrandCard,
                focusedBorderColor = BrandWhite,
                unfocusedBorderColor = BrandBorder,
                focusedTextColor = BrandWhite,
                unfocusedTextColor = BrandWhite
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            val filtered = predefinedDoubts.filter {
                it.pattern.lowercase().contains(searchBy.lowercase()) ||
                it.question.lowercase().contains(searchBy.lowercase())
            }

            items(filtered) { item ->
                val index = predefinedDoubts.indexOf(item)
                val isExpanded = expandedIndex == index

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { expandedIndex = if (isExpanded) -1 else index }
                        .border(1.dp, if (isExpanded) AccentAmber else BrandBorder, RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = BrandCard)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = item.pattern.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = AccentAmber,
                                fontWeight = FontWeight.Bold
                            )
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = null,
                                tint = BrandMuted
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = item.question,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = BrandWhite
                        )

                        AnimatedVisibility(visible = isExpanded) {
                            Column {
                                Spacer(modifier = Modifier.height(12.dp))
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(BrandDark, RoundedCornerShape(8.dp))
                                        .padding(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .width(3.dp)
                                            .height(50.dp)
                                            .background(AccentAmber)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = item.answer,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = BrandMutedLight,
                                        lineHeight = 20.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

data class PatternDoubtItem(val pattern: String, val question: String, val answer: String)

fun createImageUri(context: Context): Uri {
    val imageFile = File(
        context.getExternalFilesDir(Environment.DIRECTORY_PICTURES),
        "tensor_ocr_${System.currentTimeMillis()}.jpg"
    )
    return FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        imageFile
    )
}

@Composable
fun OcrDoubtPage(viewModel: DoubtViewModel, onAskPrepared: () -> Unit) {
    val context = LocalContext.current
    val isProcessing by viewModel.ocrIsProcessing.collectAsState()
    val capturedImageUri by viewModel.ocrCapturedImageUri.collectAsState()
    val extractedText by viewModel.ocrExtractedText.collectAsState()
    val ocrError by viewModel.ocrError.collectAsState()
    val ocrDoubtSubmitted by viewModel.ocrDoubtSubmitted.collectAsState()

    var localTempUri by remember { mutableStateOf<Uri?>(null) }

    LaunchedEffect(ocrDoubtSubmitted) {
        if (ocrDoubtSubmitted) {
            onAskPrepared() // automatically switch tab to Chat tab
        }
    }

    // Launchers
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            localTempUri?.let { uri ->
                viewModel.processImage(uri, context)
            }
        }
    }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        uri?.let {
            viewModel.processImage(it, context)
        }
    }

    val legacyGalleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            viewModel.processImage(it, context)
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            val uri = createImageUri(context)
            localTempUri = uri
            cameraLauncher.launch(uri)
        }
    }

    val storagePermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            try {
                photoPickerLauncher.launch(
                    androidx.activity.result.PickVisualMediaRequest(
                        ActivityResultContracts.PickVisualMedia.ImageOnly
                    )
                )
            } catch (e: Exception) {
                legacyGalleryLauncher.launch("image/*")
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (capturedImageUri == null) {
            Spacer(modifier = Modifier.weight(0.2f))
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = BrandMuted,
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Take a Photo of a DSA Problem",
                style = MaterialTheme.typography.headlineMedium,
                color = BrandWhite,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Capture a screenshot or camera snap of a LeetCode prompt or DSA notes. Our on-device AI Tutor will extract and analyze it instantly.",
                style = MaterialTheme.typography.bodyMedium,
                color = BrandMuted,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val permissionCheck = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.CAMERA
                    )
                    if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
                        val uri = createImageUri(context)
                        localTempUri = uri
                        cameraLauncher.launch(uri)
                    } else {
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                border = BorderStroke(1.dp, BrandBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("ocr_take_photo_btn")
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Add, contentDescription = null, tint = BrandWhite)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Capture Camera Photo", color = BrandWhite, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(
                onClick = {
                    val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        Manifest.permission.READ_MEDIA_IMAGES
                    } else {
                        Manifest.permission.READ_EXTERNAL_STORAGE
                    }
                    val permissionCheck = ContextCompat.checkSelfPermission(context, permission)
                    if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
                        try {
                            photoPickerLauncher.launch(
                                androidx.activity.result.PickVisualMediaRequest(
                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                )
                            )
                        } catch (e: Exception) {
                            legacyGalleryLauncher.launch("image/*")
                        }
                    } else {
                        storagePermissionLauncher.launch(permission)
                    }
                },
                border = BorderStroke(1.dp, BrandBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("ocr_gallery_btn")
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.List, contentDescription = null, tint = BrandWhite)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Select from Gallery", color = BrandWhite, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.weight(0.3f))
        } else {
            // Preview selected image and display status
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, BrandBorder, RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = BrandCard)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    AsyncImage(
                        model = capturedImageUri,
                        contentDescription = "Captured Image",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    // Overlay blur or dark screen
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.5f))
                    )

                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (isProcessing) {
                            CircularProgressIndicator(color = AccentAmber, modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Running On-Device OCR...", color = BrandWhite, style = MaterialTheme.typography.bodyMedium)
                        } else {
                            Icon(Icons.Default.Check, contentDescription = null, tint = BrandGreenDim, modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Image Scan Successful", color = BrandWhite, style = MaterialTheme.typography.bodyMedium)
                        }
                    }

                    IconButton(
                        onClick = { viewModel.retakePhoto() },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                            .background(Color.Black.copy(alpha = 0.6f), CircleShape)
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Clear", tint = BrandWhite)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "EXTRACTED PROBLEM TEXT",
                style = MaterialTheme.typography.labelSmall,
                color = BrandWhite,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(BrandCard)
                    .border(1.dp, BrandBorder, RoundedCornerShape(8.dp))
                    .padding(14.dp)
            ) {
                val displayText = when {
                    isProcessing -> "Analyzing image..."
                    ocrError != null -> ocrError ?: ""
                    extractedText.isNullOrEmpty() -> "[No text detected in selected image]"
                    else -> extractedText ?: ""
                }
                
                Text(
                    text = displayText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (ocrError != null) Color.Red else BrandWhite,
                    fontFamily = monoFont
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { viewModel.retakePhoto() },
                    border = BorderStroke(1.dp, BrandBorder),
                    modifier = Modifier
                        .weight(0.4f)
                        .height(52.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Refresh, contentDescription = null, tint = BrandWhite)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Retake", color = BrandWhite)
                    }
                }

                Button(
                    onClick = {
                        extractedText?.let {
                            if (it.trim().isNotEmpty()) {
                                viewModel.submitExtractedTextAsDoubt(it)
                            }
                        }
                    },
                    enabled = !isProcessing && !extractedText.isNullOrBlank() && ocrError == null,
                    colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                    border = BorderStroke(1.dp, BrandBorder),
                    modifier = Modifier
                        .weight(0.6f)
                        .height(52.dp)
                        .testTag("ocr_ask_btn")
                ) {
                    Text("Ask Tutor →", color = BrandWhite, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun DoubtHistoryPage(
    viewModel: DoubtViewModel,
    onReplay: (String) -> Unit
) {
    val history by viewModel.history.collectAsState()
    val sdf = SimpleDateFormat("MMM d, h:mm a", Locale.getDefault())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (history.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.List,
                        contentDescription = null,
                        tint = BrandBorder,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "No doubt history yet",
                        color = BrandMuted,
                        style = MaterialTheme.typography.headlineMedium
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(history) { entry ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .border(1.dp, BrandBorder, RoundedCornerShape(12.dp))
                            .clickable { onReplay(entry.question) },
                        colors = CardDefaults.cardColors(containerColor = BrandCard)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .background(BrandDark, RoundedCornerShape(6.dp))
                                        .border(1.dp, BrandBorder, RoundedCornerShape(6.dp))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = entry.patternTag ?: "General",
                                        color = BrandWhite,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = sdf.format(Date(entry.timestamp)),
                                        color = BrandMuted,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    IconButton(
                                        onClick = { viewModel.deleteHistoryItem(entry.id) },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = "Delete",
                                            tint = Color.Red.copy(alpha = 0.7f),
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "❓ \"${entry.question}\"",
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Bold,
                                color = BrandWhite
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = entry.answer,
                                style = MaterialTheme.typography.bodyMedium,
                                color = BrandMuted,
                                maxLines = 2,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
