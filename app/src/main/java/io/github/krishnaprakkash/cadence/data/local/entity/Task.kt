package io.github.krishnaprakkash.cadence.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "task")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String? = null,
    val isDone: Boolean = false,
    val deadline: Long? = null,
    val recurrenceRule: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val completedAt: Long? = null
)