package com.snow.productivity.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import com.snow.productivity.ui.theme.Strings
import com.snow.productivity.viewmodel.ProductivityViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(onBack: () -> Unit, viewModel: ProductivityViewModel) {
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Work") }
    var showSuccess by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    // Show success animation; navigate back when it finishes
    if (showSuccess) {
        SuccessAnimationDialog(onDone = onBack)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Yangi vazifa qo'shish") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Orqaga")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    "Vazifa sarlavhasi",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    placeholder = { Text("Masalan: Dizaynni yakunlash") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color(0xFF21262D)
                    )
                )
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    "Kategoriya",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    FilterChip(
                        selected = category == "Work",
                        onClick = { category = "Work" },
                        label = { Text("Ish") },
                        shape = RoundedCornerShape(8.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    FilterChip(
                        selected = category == "Personal",
                        onClick = { category = "Personal" },
                        label = { Text("Shaxsiy") },
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (title.isBlank()) {
                        Toast.makeText(context, Strings.ERROR_TITLE_EMPTY, Toast.LENGTH_SHORT).show()
                    } else {
                        focusManager.clearFocus()
                        viewModel.addTask(title, category)
                        showSuccess = true
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(Strings.SAVE, modifier = Modifier.padding(vertical = 4.dp))
            }

            TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text(Strings.CANCEL, color = Color.Gray)
            }
        }
    }
}
