package com.snow.productivity.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val category: String, // "Work" or "Personal"
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
