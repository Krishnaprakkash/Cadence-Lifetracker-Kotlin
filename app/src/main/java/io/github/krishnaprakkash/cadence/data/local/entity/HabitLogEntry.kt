package io.github.krishnaprakkash.cadence.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class SessionMode {STOPWATCH, COUNTDOWN }

@Entity(
    tableName = "habit_log_entry",
    foreignKeys = [
        ForeignKey(
            entity = Habit::class,
            parentColumns = ["id"],
            childColumns = ["habitId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("habitId"), Index("timestamp")]
)
data class HabitLogEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val habitId: Long,
    val timestamp: Long,
    val value: Float,
    val sessionMode: SessionMode? = null,
    val note: String? = null
)