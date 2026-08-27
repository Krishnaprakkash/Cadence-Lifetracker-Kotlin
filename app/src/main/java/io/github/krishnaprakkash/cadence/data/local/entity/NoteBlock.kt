package io.github.krishnaprakkash.cadence.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class NoteBlockType { TEXT, CHECKLIST_ITEM }

@Entity(
    tableName = "note_block",
    foreignKeys = [ForeignKey(
        entity = Note::class,
        parentColumns = ["id"],
        childColumns = ["noteId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("noteId")]
)
data class NoteBlock(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val noteId: Long,
    val blockType: NoteBlockType,
    val text: String,
    val isChecked: Boolean? = null, // non-null only when blockType == CHECKLIST_ITEM
    val position: Int
)