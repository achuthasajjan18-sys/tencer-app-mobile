package com.example.ui.notes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteEditorSheet(
    patternId: String,
    patternName: String,
    initialContent: String,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = BrandCard,
        contentColor = BrandWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .navigationBarsPadding()
        ) {
            Text(
                text = "Notes — $patternName",
                style = MaterialTheme.typography.headlineMedium,
                color = BrandWhite,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))

            var noteText by remember { mutableStateOf(initialContent) }

            BasicTextField(
                value = noteText,
                onValueChange = { noteText = it },
                textStyle = TextStyle(
                    color = BrandWhite,
                    fontFamily = monoFont,
                    fontSize = 14.sp
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 150.dp)
                    .background(BrandDark, RoundedCornerShape(12.dp))
                    .border(1.dp, BrandBorder, RoundedCornerShape(12.dp))
                    .padding(16.dp)
                    .testTag("note_text_field"),
                decorationBox = { innerTextField ->
                    if (noteText.isEmpty()) {
                        Text(
                            "Type your personal notes, insights, or recognition rules here...",
                            color = BrandMuted,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    innerTextField()
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onDismiss,
                    border = BorderStroke(1.dp, BrandBorder),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = BrandWhite),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancel")
                }

                Button(
                    onClick = {
                        onSave(noteText)
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                    border = BorderStroke(1.dp, BrandBorder),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("note_save_btn")
                ) {
                    Text("Save Note", color = BrandWhite, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
