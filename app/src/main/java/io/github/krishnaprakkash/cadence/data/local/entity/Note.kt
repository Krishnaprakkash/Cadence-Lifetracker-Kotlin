package io.github.krishnaprakkash.cadence.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class NoteType { FREEFORM, CHECKLIST }

@Entity(tableName = "note")
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String?,
    val type: NoteType?, // null only for the daily note (block-based)
    val content: String?, // used only when type == FREEFORM
    val isDailyNote: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long
)