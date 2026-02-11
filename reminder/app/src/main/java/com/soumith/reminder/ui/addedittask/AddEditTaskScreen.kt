package com.soumith.reminder.ui.addedittask

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.soumith.reminder.R
import com.soumith.reminder.data.local.entity.Priority
import com.soumith.reminder.data.local.entity.RecurringType
import com.soumith.reminder.ui.theme.*
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTaskScreen(
    viewModel: AddEditTaskViewModel,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val title by viewModel.title.collectAsState()
    val description by viewModel.description.collectAsState()
    val notes by viewModel.notes.collectAsState()
    val priority by viewModel.priority.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val dueDate by viewModel.dueDate.collectAsState()
    val reminderTime by viewModel.reminderTime.collectAsState()
    val recurringType by viewModel.recurringType.collectAsState()
    val subtasks by viewModel.subtasks.collectAsState()
    val categories by viewModel.categories.collectAsState()
    val isSaving by viewModel.isSaving.collectAsState()
    
    var showCategoryDialog by remember { mutableStateOf(false) }
    var showRecurringDialog by remember { mutableStateOf(false) }
    var newSubtaskText by remember { mutableStateOf("") }
    
    val context = LocalContext.current
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.add_task)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    TextButton(
                        onClick = {
                            viewModel.saveTask(onNavigateBack)
                        },
                        enabled = title.isNotBlank() && !isSaving
                    ) {
                        Text(stringResource(R.string.save))
                    }
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Title
            OutlinedTextField(
                value = title,
                onValueChange = { viewModel.setTitle(it) },
                label = { Text(stringResource(R.string.task_title)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            // Description
            OutlinedTextField(
                value = description,
                onValueChange = { viewModel.setDescription(it) },
                label = { Text(stringResource(R.string.task_description)) },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2,
                maxLines = 4
            )
            
            // Priority Selection
            Text(
                text = stringResource(R.string.priority),
                style = MaterialTheme.typography.titleSmall
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PriorityChip(
                    priority = Priority.HIGH,
                    selected = priority == Priority.HIGH,
                    onClick = { viewModel.setPriority(Priority.HIGH) }
                )
                PriorityChip(
                    priority = Priority.MEDIUM,
                    selected = priority == Priority.MEDIUM,
                    onClick = { viewModel.setPriority(Priority.MEDIUM) }
                )
                PriorityChip(
                    priority = Priority.LOW,
                    selected = priority == Priority.LOW,
                    onClick = { viewModel.setPriority(Priority.LOW) }
                )
            }
            
            // Due Date
            OutlinedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        showDateTimePicker(
                            context = context,
                            initialDateTime = dueDate ?: LocalDateTime.now(),
                            onDateTimeSelected = { viewModel.setDueDate(it) }
                        )
                    }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = stringResource(R.string.due_date),
                            style = MaterialTheme.typography.titleSmall
                        )
                        if (dueDate != null) {
                            Text(
                                text = dueDate!!.format(DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm")),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = null
                    )
                }
            }
            
            // Reminder Time
            OutlinedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        showDateTimePicker(
                            context = context,
                            initialDateTime = reminderTime ?: LocalDateTime.now(),
                            onDateTimeSelected = { viewModel.setReminderTime(it) }
                        )
                    }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Reminder",
                            style = MaterialTheme.typography.titleSmall
                        )
                        if (reminderTime != null) {
                            Text(
                                text = reminderTime!!.format(DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm")),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = null
                    )
                }
            }
            
            // Category Selection
            OutlinedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showCategoryDialog = true }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = stringResource(R.string.category),
                            style = MaterialTheme.typography.titleSmall
                        )
                        if (selectedCategory != null) {
                            Text(
                                text = selectedCategory!!.name,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.Default.Category,
                        contentDescription = null
                    )
                }
            }
            
            // Notes
            OutlinedTextField(
                value = notes,
                onValueChange = { viewModel.setNotes(it) },
                label = { Text(stringResource(R.string.task_notes)) },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 6
            )
            
            // Subtasks
            Text(
                text = "Subtasks",
                style = MaterialTheme.typography.titleSmall
            )
            
            subtasks.forEach { subtask ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = subtask.isCompleted,
                        onCheckedChange = { viewModel.toggleSubtaskCompletion(subtask) }
                    )
                    Text(
                        text = subtask.title,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { viewModel.removeSubtask(subtask) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Remove subtask")
                    }
                }
            }
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = newSubtaskText,
                    onValueChange = { newSubtaskText = it },
                    label = { Text("Add subtask") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                IconButton(
                    onClick = {
                        if (newSubtaskText.isNotBlank()) {
                            viewModel.addSubtask(newSubtaskText)
                            newSubtaskText = ""
                        }
                    }
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add subtask")
                }
            }
        }
    }
    
    // Category Dialog
    if (showCategoryDialog) {
        AlertDialog(
            onDismissRequest = { showCategoryDialog = false },
            title = { Text("Select Category") },
            text = {
                Column {
                    categories.forEach { category ->
                        TextButton(
                            onClick = {
                                viewModel.setCategory(category)
                                showCategoryDialog = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(category.name)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showCategoryDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun PriorityChip(
    priority: Priority,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = {
            Text(
                when (priority) {
                    Priority.HIGH -> stringResource(R.string.high_priority)
                    Priority.MEDIUM -> stringResource(R.string.medium_priority)
                    Priority.LOW -> stringResource(R.string.low_priority)
                }
            )
        },
        leadingIcon = {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .padding(2.dp)
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = MaterialTheme.shapes.small,
                    color = when (priority) {
                        Priority.HIGH -> HighPriorityRed
                        Priority.MEDIUM -> MediumPriorityOrange
                        Priority.LOW -> LowPriorityGreen
                    }
                ) {}
            }
        },
        modifier = modifier
    )
}

private fun showDateTimePicker(
    context: android.content.Context,
    initialDateTime: LocalDateTime,
    onDateTimeSelected: (LocalDateTime) -> Unit
) {
    var selectedDate = initialDateTime
    
    DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            selectedDate = LocalDateTime.of(year, month + 1, dayOfMonth, selectedDate.hour, selectedDate.minute)
            
            TimePickerDialog(
                context,
                { _, hourOfDay, minute ->
                    selectedDate = selectedDate.withHour(hourOfDay).withMinute(minute)
                    onDateTimeSelected(selectedDate)
                },
                selectedDate.hour,
                selectedDate.minute,
                true
            ).show()
        },
        initialDateTime.year,
        initialDateTime.monthValue - 1,
        initialDateTime.dayOfMonth
    ).show()
}
