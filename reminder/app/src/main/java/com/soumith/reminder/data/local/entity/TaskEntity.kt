package com.soumith.reminder.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val notes: String = "",
    val priority: Priority,
    val categoryId: Long?,
    val dueDate: LocalDateTime?,
    val reminderTime: LocalDateTime?,
    val isCompleted: Boolean = false,
    val completedAt: LocalDateTime? = null,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val isArchived: Boolean = false,
    val recurringType: RecurringType = RecurringType.NONE,
    val recurringInterval: Int = 0
)

enum class Priority {
    LOW, MEDIUM, HIGH
}

enum class RecurringType {
    NONE, DAILY, WEEKLY, MONTHLY, CUSTOM
}
