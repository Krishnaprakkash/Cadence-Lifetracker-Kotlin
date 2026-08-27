package io.github.krishnaprakkash.cadence.data.repository

import io.github.krishnaprakkash.cadence.data.local.entity.Note
import io.github.krishnaprakkash.cadence.data.local.entity.NoteBlock
import io.github.krishnaprakkash.cadence.data.local.entity.NoteChecklistItem
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun getAllNonDailyNotes(): Flow<List<Note>>
    fun getDailyNote(): Flow<Note?>
    fun getNoteById(id: Long): Flow<Note?>
    fun searchNotesByTitle(query: String): Flow<List<Note>>
    suspend fun insertNote(note: Note): Long
    suspend fun updateNote(note: Note)
    suspend fun deleteNote(note: Note)
    suspend fun updateNoteContent(noteId: Long, title: String?, content: String?, updatedAt: Long)

    // Regular checklist notes
    fun getChecklistItemsForNote(noteId: Long): Flow<List<NoteChecklistItem>>
    suspend fun insertChecklistItem(item: NoteChecklistItem): Long
    suspend fun insertAllChecklistItems(items: List<NoteChecklistItem>)
    suspend fun updateChecklistItem(item: NoteChecklistItem)
    suspend fun updateAllChecklistItems(items: List<NoteChecklistItem>)
    suspend fun deleteChecklistItem(item: NoteChecklistItem)
    suspend fun setChecklistItemChecked(itemId: Long, isChecked: Boolean)
    suspend fun updateChecklistItemPosition(itemId: Long, position: Int)

    // Daily note blocks
    fun getBlocksForNote(noteId: Long): Flow<List<NoteBlock>>
    suspend fun insertBlock(item: NoteBlock): Long
    suspend fun insertAllBlocks(items: List<NoteBlock>)
    suspend fun updateBlock(item: NoteBlock)
    suspend fun updateAllBlocks(items: List<NoteBlock>)
    suspend fun deleteBlock(item: NoteBlock)
    suspend fun setBlockChecked(itemId: Long, isChecked: Boolean)
    suspend fun updateBlockPosition(itemId: Long, position: Int)
    suspend fun clearBlocksForNote(noteId: Long)
}