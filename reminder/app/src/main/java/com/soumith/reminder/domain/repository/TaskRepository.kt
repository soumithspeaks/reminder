package com.soumith.reminder.domain.repository

import com.soumith.reminder.data.local.dao.CategoryDao
import com.soumith.reminder.data.local.dao.SubtaskDao
import com.soumith.reminder.data.local.dao.TaskDao
import com.soumith.reminder.data.local.entity.Priority
import com.soumith.reminder.data.local.entity.SubtaskEntity
import com.soumith.reminder.data.local.entity.TaskEntity
import com.soumith.reminder.domain.model.Category
import com.soumith.reminder.domain.model.Subtask
import com.soumith.reminder.domain.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime

class TaskRepository(
    private val taskDao: TaskDao,
    private val categoryDao: CategoryDao,
    private val subtaskDao: SubtaskDao
) {
    fun getAllTasks(): Flow<List<Task>> {
        return taskDao.getAllTasks().map { tasks ->
            tasks.map { taskEntity ->
                taskEntity.toDomainModel(
                    category = taskEntity.categoryId?.let { categoryDao.getCategoryByIdOnce(it)?.toDomainModel() },
                    subtasks = subtaskDao.getSubtasksForTask(taskEntity.id).map { it.map { s -> s.toDomainModel() } }
                )
            }
        }
    }
    
    fun getActiveTasks(): Flow<List<Task>> {
        return taskDao.getActiveTasks().combineWithCategoriesAndSubtasks()
    }
    
    fun getCompletedTasks(): Flow<List<Task>> {
        return taskDao.getCompletedTasks().combineWithCategoriesAndSubtasks()
    }
    
    fun getTaskById(taskId: Long): Flow<Task?> {
        return taskDao.getTaskById(taskId).map { taskEntity ->
            taskEntity?.let {
                val category = it.categoryId?.let { catId -> categoryDao.getCategoryByIdOnce(catId)?.toDomainModel() }
                val subtasks = subtaskDao.getSubtasksForTask(it.id)
                it.toDomainModel(category, subtasks.map { list -> list.map { s -> s.toDomainModel() } })
            }
        }
    }
    
    fun getTasksByCategory(categoryId: Long): Flow<List<Task>> {
        return taskDao.getTasksByCategory(categoryId).combineWithCategoriesAndSubtasks()
    }
    
    fun getTasksForDate(startOfDay: LocalDateTime, endOfDay: LocalDateTime): Flow<List<Task>> {
        return taskDao.getTasksForDate(startOfDay, endOfDay).combineWithCategoriesAndSubtasks()
    }
    
    fun getTasksByPriority(priority: Priority): Flow<List<Task>> {
        return taskDao.getTasksByPriority(priority).combineWithCategoriesAndSubtasks()
    }
    
    fun searchTasks(query: String): Flow<List<Task>> {
        return taskDao.searchTasks(query).combineWithCategoriesAndSubtasks()
    }
    
    suspend fun insertTask(task: Task): Long {
        val taskId = taskDao.insertTask(task.toEntity())
        task.subtasks.forEach { subtask ->
            subtaskDao.insertSubtask(subtask.toEntity(taskId))
        }
        return taskId
    }
    
    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task.toEntity())
    }
    
    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task.toEntity())
    }
    
    suspend fun deleteTaskById(taskId: Long) {
        taskDao.deleteTaskById(taskId)
    }
    
    suspend fun updateTaskCompletion(taskId: Long, isCompleted: Boolean) {
        val completedAt = if (isCompleted) LocalDateTime.now() else null
        taskDao.updateTaskCompletion(taskId, isCompleted, completedAt)
    }
    
    suspend fun archiveTask(taskId: Long) {
        taskDao.archiveTask(taskId)
    }
    
    suspend fun deleteAllCompletedTasks() {
        taskDao.deleteAllCompletedTasks()
    }
    
    // Subtask operations
    suspend fun insertSubtask(subtask: Subtask): Long {
        return subtaskDao.insertSubtask(subtask.toEntity())
    }
    
    suspend fun updateSubtask(subtask: Subtask) {
        subtaskDao.updateSubtask(subtask.toEntity())
    }
    
    suspend fun deleteSubtask(subtask: Subtask) {
        subtaskDao.deleteSubtask(subtask.toEntity())
    }
    
    suspend fun updateSubtaskCompletion(subtaskId: Long, isCompleted: Boolean) {
        subtaskDao.updateSubtaskCompletion(subtaskId, isCompleted)
    }
    
    private fun Flow<List<TaskEntity>>.combineWithCategoriesAndSubtasks(): Flow<List<Task>> {
        return this.map { tasks ->
            tasks.map { taskEntity ->
                val category = taskEntity.categoryId?.let { categoryDao.getCategoryByIdOnce(it)?.toDomainModel() }
                val subtasks = subtaskDao.getSubtasksForTask(taskEntity.id)
                taskEntity.toDomainModel(category, subtasks.map { list -> list.map { s -> s.toDomainModel() } })
            }
        }
    }
    
    private suspend fun TaskEntity.toDomainModel(
        category: Category?,
        subtasks: Flow<List<Subtask>>
    ): Task {
        return Task(
            id = id,
            title = title,
            description = description,
            notes = notes,
            priority = priority,
            category = category,
            dueDate = dueDate,
            reminderTime = reminderTime,
            isCompleted = isCompleted,
            completedAt = completedAt,
            createdAt = createdAt,
            updatedAt = updatedAt,
            isArchived = isArchived,
            recurringType = recurringType,
            recurringInterval = recurringInterval,
            subtasks = emptyList() // We'll load these separately if needed
        )
    }
    
    private fun Task.toEntity(): TaskEntity {
        return TaskEntity(
            id = id,
            title = title,
            description = description,
            notes = notes,
            priority = priority,
            categoryId = category?.id,
            dueDate = dueDate,
            reminderTime = reminderTime,
            isCompleted = isCompleted,
            completedAt = completedAt,
            createdAt = createdAt,
            updatedAt = updatedAt,
            isArchived = isArchived,
            recurringType = recurringType,
            recurringInterval = recurringInterval
        )
    }
    
    private fun Subtask.toEntity(taskId: Long? = null): SubtaskEntity {
        return SubtaskEntity(
            id = id,
            taskId = taskId ?: this.taskId,
            title = title,
            isCompleted = isCompleted,
            sortOrder = sortOrder,
            createdAt = createdAt
        )
    }
}

private fun com.soumith.reminder.data.local.entity.CategoryEntity.toDomainModel(): Category {
    return Category(
        id = id,
        name = name,
        color = color,
        icon = icon,
        createdAt = createdAt,
        sortOrder = sortOrder
    )
}

private fun SubtaskEntity.toDomainModel(): Subtask {
    return Subtask(
        id = id,
        taskId = taskId,
        title = title,
        isCompleted = isCompleted,
        sortOrder = sortOrder,
        createdAt = createdAt
    )
}
