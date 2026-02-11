package com.soumith.reminder.ui.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.soumith.reminder.data.local.entity.Priority
import com.soumith.reminder.domain.model.Task
import com.soumith.reminder.domain.repository.TaskRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalDateTime

class TasksViewModel(
    private val taskRepository: TaskRepository
) : ViewModel() {
    
    private val _selectedFilter = MutableStateFlow(TaskFilter.ALL)
    val selectedFilter = _selectedFilter.asStateFlow()
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()
    
    val tasks: StateFlow<List<Task>> = combine(
        _selectedFilter,
        _searchQuery
    ) { filter, query ->
        Pair(filter, query)
    }.flatMapLatest { (filter, query) ->
        when {
            query.isNotEmpty() -> taskRepository.searchTasks(query)
            else -> when (filter) {
                TaskFilter.ALL -> taskRepository.getActiveTasks()
                TaskFilter.TODAY -> {
                    val today = LocalDate.now()
                    val startOfDay = today.atStartOfDay()
                    val endOfDay = today.plusDays(1).atStartOfDay()
                    taskRepository.getTasksForDate(startOfDay, endOfDay)
                }
                TaskFilter.UPCOMING -> taskRepository.getActiveTasks()
                TaskFilter.COMPLETED -> taskRepository.getCompletedTasks()
                TaskFilter.HIGH_PRIORITY -> taskRepository.getTasksByPriority(Priority.HIGH)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
    
    fun setFilter(filter: TaskFilter) {
        _selectedFilter.value = filter
    }
    
    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }
    
    fun toggleTaskCompletion(taskId: Long, isCompleted: Boolean) {
        viewModelScope.launch {
            taskRepository.updateTaskCompletion(taskId, !isCompleted)
        }
    }
    
    fun deleteTask(taskId: Long) {
        viewModelScope.launch {
            taskRepository.deleteTaskById(taskId)
        }
    }
    
    fun archiveTask(taskId: Long) {
        viewModelScope.launch {
            taskRepository.archiveTask(taskId)
        }
    }
}

enum class TaskFilter {
    ALL, TODAY, UPCOMING, COMPLETED, HIGH_PRIORITY
}
