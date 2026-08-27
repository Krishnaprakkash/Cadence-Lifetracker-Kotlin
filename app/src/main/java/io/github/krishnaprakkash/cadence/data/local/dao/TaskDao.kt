package io.github.krishnaprakkash.cadence.data.local.dao

import androidx.room.*
import io.github.krishnaprakkash.cadence.data.local.entity.Task
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Query("SELECT * FROM task ORDER BY deadline ASC")
    fun getAll(): Flow<List<Task>>

    @Query("SELECT * FROM task WHERE isDone = 0 ORDER BY deadline ASC")
    fun getIncomplete(): Flow<List<Task>>

    @Query("SELECT * FROM task WHERE id = :id")
    fun getById(id: Long): Flow<Task?>

    @Query("SELECT * FROM task WHERE deadline IS NOT NULL")
    fun getWithDeadlines(): Flow<List<Task>>

    @Insert
    suspend fun insert(task: Task): Long

    @Update
    suspend fun update(task: Task)

    @Delete
    suspend fun delete(task: Task)

    @Query("UPDATE task SET isDone = :isDone, completedAt = :completedAt WHERE id = :taskId")
    suspend fun setDone(taskId: Long, isDone: Boolean, completedAt: Long?)
}