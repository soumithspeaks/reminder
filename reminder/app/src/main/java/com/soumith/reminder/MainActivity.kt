package com.soumith.reminder

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.soumith.reminder.domain.repository.CategoryRepository
import com.soumith.reminder.domain.repository.TaskRepository
import com.soumith.reminder.ui.addedittask.AddEditTaskScreen
import com.soumith.reminder.ui.addedittask.AddEditTaskViewModel
import com.soumith.reminder.ui.categories.CategoriesScreen
import com.soumith.reminder.ui.categories.CategoriesViewModel
import com.soumith.reminder.ui.navigation.MainScreen
import com.soumith.reminder.ui.tasks.TasksViewModel
import com.soumith.reminder.ui.theme.ReminderTheme

class MainActivity : ComponentActivity() {
    
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        // Handle permission result if needed
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Request notification permission for Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
        
        val database = (application as ReminderApplication).database
        val taskRepository = TaskRepository(
            database.taskDao(),
            database.categoryDao(),
            database.subtaskDao()
        )
        val categoryRepository = CategoryRepository(database.categoryDao())
        
        setContent {
            ReminderTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ReminderApp(
                        taskRepository = taskRepository,
                        categoryRepository = categoryRepository
                    )
                }
            }
        }
    }
}

@Composable
fun ReminderApp(
    taskRepository: TaskRepository,
    categoryRepository: CategoryRepository
) {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = "main"
    ) {
        composable("main") {
            val tasksViewModel: TasksViewModel = viewModel(
                factory = TasksViewModelFactory(taskRepository)
            )
            val categoriesViewModel: CategoriesViewModel = viewModel(
                factory = CategoriesViewModelFactory(categoryRepository)
            )
            
            MainScreen(
                tasksViewModel = tasksViewModel,
                categoriesViewModel = categoriesViewModel,
                onTaskClick = { taskId ->
                    navController.navigate("edit_task/$taskId")
                },
                onAddTaskClick = {
                    navController.navigate("add_task")
                },
                onDeleteAllCompleted = {
                    // Handle delete all completed
                }
            )
        }
        
        composable("add_task") {
            val addTaskViewModel: AddEditTaskViewModel = viewModel(
                factory = AddEditTaskViewModelFactory(
                    taskRepository,
                    categoryRepository,
                    null
                )
            )
            
            AddEditTaskScreen(
                viewModel = addTaskViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable("edit_task/{taskId}") { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId")?.toLongOrNull()
            val editTaskViewModel: AddEditTaskViewModel = viewModel(
                factory = AddEditTaskViewModelFactory(
                    taskRepository,
                    categoryRepository,
                    taskId
                )
            )
            
            AddEditTaskScreen(
                viewModel = editTaskViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
