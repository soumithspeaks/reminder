package com.soumith.reminder.domain.model

import com.soumith.reminder.data.local.entity.Priority
import com.soumith.reminder.data.local.entity.RecurringType
import java.time.LocalDateTime

data class Task(
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val notes: String = "",
    val priority: Priority,
    val category: Category?,
    val dueDate: LocalDateTime?,
    val reminderTime: LocalDateTime?,
    val isCompleted: Boolean = false,
    val completedAt: LocalDateTime? = null,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val isArchived: Boolean = false,
    val recurringType: RecurringType = RecurringType.NONE,
    val recurringInterval: Int = 0,
    val subtasks: List<Subtask> = emptyList()
)
