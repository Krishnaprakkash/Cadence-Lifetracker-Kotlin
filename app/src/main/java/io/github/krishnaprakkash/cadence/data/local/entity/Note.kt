package io.github.krishnaprakkash.cadence.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class NoteType { FREEFORM, CHECKLIST }

@Entity(tableName = "note")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String? = null,
    val type: NoteType,
    val content: String? = null,
    val isDailyNote: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)