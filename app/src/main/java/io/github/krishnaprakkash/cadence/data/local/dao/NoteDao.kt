package io.github.krishnaprakkash.cadence.data.local.dao

import androidx.room.*
import io.github.krishnaprakkash.cadence.data.local.entity.Note
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Query("SELECT * FROM note WHERE isDailyNote = 0 ORDER BY updatedAt Desc")
    fun getAllNonDaily(): Flow<List<Note>>

    @Query("SELECT * FROM note WHERE isDailyNote = 1 LIMIT 1")
    fun getDailyNote(): Flow<Note?>

    @Query("SELECT * FROM note WHERE id = :id")
    fun getById(id: Long): Flow<Note?>

    @Query("SELECT * FROM note WHERE isDailyNote = 0 AND title like '%' || :query || '%'")
    fun searchByTitle(query: String): Flow<List<Note>>

    @Insert
    suspend fun insert(note: Note): Long

    @Update
    suspend fun update(note: Note)

    @Delete
    suspend fun delete(note: Note)

    @Query("UPDATE note SET title = :title, content = :content, updatedAt = :updatedAt WHERE id = :noteId")
        suspend fun updateContent(noteId: Long, title: String?, content: String?, updatedAt: Long)

    @Query("DELETE FROM note WHERE isDailyNote = 1")
    suspend fun clearDailyNote()
}