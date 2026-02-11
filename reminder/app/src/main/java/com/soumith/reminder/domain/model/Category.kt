package com.soumith.reminder.domain.model

import java.time.LocalDateTime

data class Category(
    val id: Long = 0,
    val name: String,
    val color: String,
    val icon: String = "",
    val createdAt: LocalDateTime,
    val sortOrder: Int = 0
)
