package com.snow.productivity.repository

import com.snow.productivity.data.local.dao.NoteDao
import com.snow.productivity.data.local.dao.TaskDao
import com.snow.productivity.data.local.entity.Note
import com.snow.productivity.data.local.entity.Task
import kotlinx.coroutines.flow.Flow

class ProductivityRepository(
    private val noteDao: NoteDao,
    private val taskDao: TaskDao
) {
    val recentNotes: Flow<List<Note>> = noteDao.getRecentNotes()
    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()
    
    val recentTasks: Flow<List<Task>> = taskDao.getRecentActiveTasks()
    val allTasks: Flow<List<Task>> = taskDao.getAllTasks()

    suspend fun insertNote(note: Note) = noteDao.insertNote(note)
    suspend fun deleteNote(note: Note) = noteDao.deleteNote(note)

    suspend fun insertTask(task: Task) = taskDao.insertTask(task)
    suspend fun updateTask(task: Task) = taskDao.updateTask(task)
    suspend fun deleteTask(task: Task) = taskDao.deleteTask(task)
}
