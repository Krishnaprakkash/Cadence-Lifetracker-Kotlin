package io.github.krishnaprakkash.cadence.data.repository

import io.github.krishnaprakkash.cadence.data.local.dao.NoteDao
import io.github.krishnaprakkash.cadence.data.local.dao.NoteChecklistItemDao
import io.github.krishnaprakkash.cadence.data.local.entity.Note
import io.github.krishnaprakkash.cadence.data.local.entity.NoteChecklistItem
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NoteRepositoryImpl @Inject constructor(
    private val noteDao: NoteDao,
    private val checklistItemDao: NoteChecklistItemDao
) : NoteRepository {
    override fun getAllNonDailyNotes(): Flow<List<Note>> =
        noteDao.getAllNonDaily()
    override fun getDailyNote(): Flow<Note?> =
        noteDao.getDailyNote()
    override fun getNoteById(id: Long): Flow<Note?> =
        noteDao.getById(id)
    override fun searchNotesByTitle(query: String): Flow<List<Note>> =
        noteDao.searchByTitle(query)
    override suspend fun insertNote(note: Note): Long =
        noteDao.insert(note)
    override suspend fun updateNote(note: Note) =
        noteDao.update(note)
    override suspend fun deleteNote(note: Note) =
        noteDao.delete(note)
    override suspend fun updateNoteContent(noteId: Long, title: String?, content: String?, updatedAt: Long) =
        noteDao.updateContent(noteId, title, content, updatedAt)
    override suspend fun wipeDailyNoteContent() =
        noteDao.clearDailyNote()

    override fun getChecklistItemsForNote(noteId: Long): Flow<List<NoteChecklistItem>> =
        checklistItemDao.getForNote(noteId)

    override suspend fun insertChecklistItem(item: NoteChecklistItem): Long =
        checklistItemDao.insert(item)

    override suspend fun insertAllChecklistItems(items: List<NoteChecklistItem>) =
        checklistItemDao.insertAll(items)

    override suspend fun updateChecklistItem(item: NoteChecklistItem) =
        checklistItemDao.update(item)

    override suspend fun updateAllChecklistItems(items: List<NoteChecklistItem>) =
        checklistItemDao.updateAll(items)

    override suspend fun deleteChecklistItem(item: NoteChecklistItem) =
        checklistItemDao.delete(item)

    override suspend fun setChecklistItemChecked(itemId: Long, isChecked: Boolean) =
        checklistItemDao.setChecked(itemId, isChecked)

    override suspend fun updateChecklistItemPosition(itemId: Long, position: Int) =
        checklistItemDao.updatePosition(itemId, position)
}