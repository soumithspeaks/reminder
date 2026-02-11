package com.soumith.reminder.ui.addedittask

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.soumith.reminder.data.local.entity.Priority
import com.soumith.reminder.data.local.entity.RecurringType
import com.soumith.reminder.domain.model.Category
import com.soumith.reminder.domain.model.Subtask
import com.soumith.reminder.domain.model.Task
import com.soumith.reminder.domain.repository.CategoryRepository
import com.soumith.reminder.domain.repository.TaskRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDateTime

class AddEditTaskViewModel(
    private val taskRepository: TaskRepository,
    private val categoryRepository: CategoryRepository,
    private val taskId: Long? = null
) : ViewModel() {
    
    private val _title = MutableStateFlow("")
    val title = _title.asStateFlow()
    
    private val _description = MutableStateFlow("")
    val description = _description.asStateFlow()
    
    private val _notes = MutableStateFlow("")
    val notes = _notes.asStateFlow()
    
    private val _priority = MutableStateFlow(Priority.MEDIUM)
    val priority = _priority.asStateFlow()
    
    private val _selectedCategory = MutableStateFlow<Category?>(null)
    val selectedCategory = _selectedCategory.asStateFlow()
    
    private val _dueDate = MutableStateFlow<LocalDateTime?>(null)
    val dueDate = _dueDate.asStateFlow()
    
    private val _reminderTime = MutableStateFlow<LocalDateTime?>(null)
    val reminderTime = _reminderTime.asStateFlow()
    
    private val _recurringType = MutableStateFlow(RecurringType.NONE)
    val recurringType = _recurringType.asStateFlow()
    
    private val _subtasks = MutableStateFlow<List<Subtask>>(emptyList())
    val subtasks = _subtasks.asStateFlow()
    
    val categories: StateFlow<List<Category>> = categoryRepository.getAllCategories()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    private val _isSaving = MutableStateFlow(false)
    val isSaving = _isSaving.asStateFlow()
    
    init {
        taskId?.let { loadTask(it) }
    }
    
    private fun loadTask(id: Long) {
        viewModelScope.launch {
            taskRepository.getTaskById(id).collect { task ->
                task?.let {
                    _title.value = it.title
                    _description.value = it.description
                    _notes.value = it.notes
                    _priority.value = it.priority
                    _selectedCategory.value = it.category
                    _dueDate.value = it.dueDate
                    _reminderTime.value = it.reminderTime
                    _recurringType.value = it.recurringType
                    _subtasks.value = it.subtasks
                }
            }
        }
    }
    
    fun setTitle(value: String) {
        _title.value = value
    }
    
    fun setDescription(value: String) {
        _description.value = value
    }
    
    fun setNotes(value: String) {
        _notes.value = value
    }
    
    fun setPriority(value: Priority) {
        _priority.value = value
    }
    
    fun setCategory(category: Category?) {
        _selectedCategory.value = category
    }
    
    fun setDueDate(dateTime: LocalDateTime?) {
        _dueDate.value = dateTime
    }
    
    fun setReminderTime(dateTime: LocalDateTime?) {
        _reminderTime.value = dateTime
    }
    
    fun setRecurringType(type: RecurringType) {
        _recurringType.value = type
    }
    
    fun addSubtask(title: String) {
        val newSubtask = Subtask(
            taskId = taskId ?: 0,
            title = title,
            sortOrder = _subtasks.value.size,
            createdAt = LocalDateTime.now()
        )
        _subtasks.value = _subtasks.value + newSubtask
    }
    
    fun removeSubtask(subtask: Subtask) {
        _subtasks.value = _subtasks.value.filter { it != subtask }
    }
    
    fun toggleSubtaskCompletion(subtask: Subtask) {
        _subtasks.value = _subtasks.value.map {
            if (it == subtask) it.copy(isCompleted = !it.isCompleted)
            else it
        }
    }
    
    fun saveTask(onSuccess: () -> Unit) {
        if (_title.value.isBlank()) return
        
        viewModelScope.launch {
            _isSaving.value = true
            try {
                val now = LocalDateTime.now()
                val task = Task(
                    id = taskId ?: 0,
                    title = _title.value,
                    description = _description.value,
                    notes = _notes.value,
                    priority = _priority.value,
                    category = _selectedCategory.value,
                    dueDate = _dueDate.value,
                    reminderTime = _reminderTime.value,
                    createdAt = now,
                    updatedAt = now,
                    recurringType = _recurringType.value,
                    subtasks = _subtasks.value
                )
                
                if (taskId == null) {
                    taskRepository.insertTask(task)
                } else {
                    taskRepository.updateTask(task)
                }
                
                onSuccess()
            } finally {
                _isSaving.value = false
            }
        }
    }
}
