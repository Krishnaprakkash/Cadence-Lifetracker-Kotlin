package io.github.krishnaprakkash.cadence.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "event",
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = Habit::class,
            parentColumns = ["id"],
            childColumns = ["linkedHabitId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("categoryId"), Index("linkedHabitId")]
)
data class Event(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String? = null,
    val isAllDay: Boolean = false,
    val startDateTime: Long,
    val endDateTime: Long,
    val recurrenceRule: String? = null,
    val categoryId: Long? = null,
    val customColorHex: String? = null,
    val linkedHabitId: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
)