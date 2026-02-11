package com.soumith.reminder.ui.tasks

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.soumith.reminder.R
import com.soumith.reminder.ui.components.EmptyState
import com.soumith.reminder.ui.components.TaskCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksScreen(
    viewModel: TasksViewModel,
    onTaskClick: (Long) -> Unit,
    onAddTaskClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val tasks by viewModel.tasks.collectAsState()
    val selectedFilter by viewModel.selectedFilter.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    
    var showSearchBar by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            Column {
                if (showSearchBar) {
                    SearchBar(
                        query = searchQuery,
                        onQueryChange = { viewModel.setSearchQuery(it) },
                        onSearchClose = {
                            showSearchBar = false
                            viewModel.setSearchQuery("")
                        }
                    )
                } else {
                    TopAppBar(
                        title = {
                            Text(
                                text = when (selectedFilter) {
                                    TaskFilter.ALL -> stringResource(R.string.all_tasks)
                                    TaskFilter.TODAY -> stringResource(R.string.today)
                                    TaskFilter.UPCOMING -> stringResource(R.string.upcoming)
                                    TaskFilter.COMPLETED -> stringResource(R.string.completed)
                                    TaskFilter.HIGH_PRIORITY -> "High Priority"
                                },
                                style = MaterialTheme.typography.headlineSmall
                            )
                        },
                        actions = {
                            IconButton(onClick = { showSearchBar = true }) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Search tasks"
                                )
                            }
                        }
                    )
                }
                
                // Filter Chips
                if (!showSearchBar) {
                    ScrollableFilterRow(
                        selectedFilter = selectedFilter,
                        onFilterSelected = { viewModel.setFilter(it) }
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddTaskClick,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.add_task)
                )
            }
        },
        modifier = modifier
    ) { paddingValues ->
        if (tasks.isEmpty()) {
            EmptyState(
                title = stringResource(R.string.no_tasks),
                description = stringResource(R.string.add_first_task),
                modifier = Modifier.padding(paddingValues)
            )
        } else {
            LazyColumn(
                contentPadding = paddingValues,
                modifier = Modifier.fillMaxSize()
            ) {
                items(
                    items = tasks,
                    key = { it.id }
                ) { task ->
                    TaskCard(
                        task = task,
                        onTaskClick = { onTaskClick(task.id) },
                        onCompleteClick = {
                            viewModel.toggleTaskCompletion(task.id, task.isCompleted)
                        },
                        onDeleteClick = {
                            viewModel.deleteTask(task.id)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearchClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        placeholder = {
            Text(stringResource(R.string.search_tasks))
        },
        singleLine = true,
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Clear search"
                    )
                }
            }
        },
        colors = TextFieldDefaults.textFieldColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScrollableFilterRow(
    selectedFilter: TaskFilter,
    onFilterSelected: (TaskFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            FilterChip(
                selected = selectedFilter == TaskFilter.ALL,
                onClick = { onFilterSelected(TaskFilter.ALL) },
                label = { Text(stringResource(R.string.all_tasks)) }
            )
        }
        item {
            FilterChip(
                selected = selectedFilter == TaskFilter.TODAY,
                onClick = { onFilterSelected(TaskFilter.TODAY) },
                label = { Text(stringResource(R.string.today)) }
            )
        }
        item {
            FilterChip(
                selected = selectedFilter == TaskFilter.UPCOMING,
                onClick = { onFilterSelected(TaskFilter.UPCOMING) },
                label = { Text(stringResource(R.string.upcoming)) }
            )
        }
        item {
            FilterChip(
                selected = selectedFilter == TaskFilter.COMPLETED,
                onClick = { onFilterSelected(TaskFilter.COMPLETED) },
                label = { Text(stringResource(R.string.completed)) }
            )
        }
        item {
            FilterChip(
                selected = selectedFilter == TaskFilter.HIGH_PRIORITY,
                onClick = { onFilterSelected(TaskFilter.HIGH_PRIORITY) },
                label = { Text("High Priority") }
            )
        }
    }
}
