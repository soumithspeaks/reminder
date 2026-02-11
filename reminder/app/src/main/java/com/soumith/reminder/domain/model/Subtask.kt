package com.soumith.reminder.domain.model

import java.time.LocalDateTime

data class Subtask(
    val id: Long = 0,
    val taskId: Long,
    val title: String,
    val isCompleted: Boolean = false,
    val sortOrder: Int = 0,
    val createdAt: LocalDateTime
)
