package com.snow.productivity.ui.screens

import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.snow.productivity.data.local.entity.Task
import com.snow.productivity.ui.navigation.Screen
import com.snow.productivity.ui.theme.DarkExpense
import com.snow.productivity.ui.theme.DarkIncome
import com.snow.productivity.ui.theme.Strings
import com.snow.productivity.viewmodel.ProductivityViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksScreen(
    onNavigate: (String) -> Unit,
    onBack: () -> Unit,
    viewModel: ProductivityViewModel
) {
    val allTasks by viewModel.allTasks.collectAsState()
    val activeTasks = allTasks.filter { !it.isCompleted }
    val completedTasks = allTasks.filter { it.isCompleted }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(Strings.TASKS_TITLE)
                        Text(
                            "${activeTasks.size} faol • ${completedTasks.size} yakunlangan",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Orqaga")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onNavigate(Screen.AddTask.route) },
                containerColor = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Vazifa qo'shish", tint = Color.White)
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { Spacer(modifier = Modifier.height(8.dp)) }

            item {
                Button(
                    onClick = { onNavigate(Screen.AddTask.route) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF161B22),
                        contentColor = MaterialTheme.colorScheme.primary
                    ),
                    border = BorderStroke(1.dp, Color(0xFF21262D))
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(Strings.ADD_NEW_TASK, style = MaterialTheme.typography.labelLarge)
                }
            }

            item {
                Text(
                    Strings.ACTIVE_TASKS,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            if (activeTasks.isEmpty()) {
                item {
                    Text(
                        Strings.NO_TASKS,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                }
            } else {
                items(activeTasks, key = { it.id }) { task ->
                    TaskItemRow(
                        task = task,
                        onToggle = { viewModel.toggleTaskCompletion(task) },
                        onDelete = {
                            viewModel.deleteTask(task)
                            Toast.makeText(context, Strings.TASK_DELETED, Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }

            item {
                Text(
                    Strings.COMPLETED_TASKS,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    modifier = Modifier.padding(top = 16.dp)
                )
            }

            if (completedTasks.isEmpty()) {
                item {
                    Text(
                        Strings.NO_COMPLETED_TASKS,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                }
            } else {
                items(completedTasks, key = { it.id }) { task ->
                    TaskItemRow(
                        task = task,
                        onToggle = { viewModel.toggleTaskCompletion(task) },
                        onDelete = {
                            viewModel.deleteTask(task)
                            Toast.makeText(context, Strings.TASK_DELETED, Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun TaskItemRow(task: Task, onToggle: () -> Unit, onDelete: () -> Unit) {
    // Smooth color transition when task is completed / uncompleted
    val cardBackground by animateColorAsState(
        targetValue = if (task.isCompleted) Color(0xFF0A0E12) else Color(0xFF0D1117),
        animationSpec = tween(durationMillis = 350),
        label = "taskCardBg"
    )
    val textColor by animateColorAsState(
        targetValue = if (task.isCompleted)
            Color(0xFF8B949E).copy(alpha = 0.45f)
        else
            Color(0xFFE6EDF3),
        animationSpec = tween(durationMillis = 350),
        label = "taskTextColor"
    )
    val categoryColor by animateColorAsState(
        targetValue = if (task.isCompleted) DarkIncome.copy(alpha = 0.4f)
        else MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
        animationSpec = tween(durationMillis = 350),
        label = "taskCategoryColor"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color(0xFF21262D)),
        colors = CardDefaults.cardColors(containerColor = cardBackground)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Checkbox with DarkIncome color when completed
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = { onToggle() },
                colors = CheckboxDefaults.colors(
                    checkedColor = DarkIncome,
                    checkmarkColor = Color.White
                )
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        textDecoration = if (task.isCompleted)
                            TextDecoration.LineThrough else TextDecoration.None
                    ),
                    color = textColor
                )
                Text(
                    text = task.category,
                    style = MaterialTheme.typography.labelSmall,
                    color = categoryColor
                )
            }
            // Delete button with DarkExpense color
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "O'chirish",
                    tint = DarkExpense.copy(alpha = 0.7f),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
