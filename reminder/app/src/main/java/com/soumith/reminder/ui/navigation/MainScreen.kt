package com.soumith.reminder.ui.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.soumith.reminder.ui.calendar.CalendarScreen
import com.soumith.reminder.ui.categories.CategoriesScreen
import com.soumith.reminder.ui.categories.CategoriesViewModel
import com.soumith.reminder.ui.components.BottomNavigationBar
import com.soumith.reminder.ui.settings.SettingsScreen
import com.soumith.reminder.ui.tasks.TasksScreen
import com.soumith.reminder.ui.tasks.TasksViewModel

@Composable
fun MainScreen(
    tasksViewModel: TasksViewModel,
    categoriesViewModel: CategoriesViewModel,
    onTaskClick: (Long) -> Unit,
    onAddTaskClick: () -> Unit,
    onDeleteAllCompleted: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(0) }
    
    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        when (selectedTab) {
            0 -> TasksScreen(
                viewModel = tasksViewModel,
                onTaskClick = onTaskClick,
                onAddTaskClick = onAddTaskClick,
                modifier = Modifier.padding(paddingValues)
            )
            1 -> CalendarScreen(
                viewModel = tasksViewModel,
                onTaskClick = onTaskClick,
                modifier = Modifier.padding(paddingValues)
            )
            2 -> CategoriesScreen(
                viewModel = categoriesViewModel,
                modifier = Modifier.padding(paddingValues)
            )
            3 -> SettingsScreen(
                onDeleteAllCompleted = onDeleteAllCompleted,
                modifier = Modifier.padding(paddingValues)
            )
        }
    }
}
