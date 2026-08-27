package io.github.krishnaprakkash.cadence.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class HabitType { TIMER, COUNTER }
enum class QuotaPeriod { DAILY, WEEKLY, MONTHLY }
enum class PartOfDay { MORNING, AFTERNOON, EVENING, NIGHT }

@Entity(
    tableName = "habit",
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = Event::class,
            parentColumns = ["id"],
            childColumns = ["linkedEventId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("categoryId"), Index("linkedEventId")]
)
data class Habit (
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val type: HabitType,
    val categoryId: Long? = null,
    val counterStepSize: Float? = null,
    val lastUsedCountdownSeconds: Int? = null,
    val quotaPeriod: QuotaPeriod? = null,
    val quotaTarget: Float? = null,
    val scheduledPartOfDay: PartOfDay? = null,
    val linkedEventId: Long? = null,
    val activeSessionStartedAt: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
)