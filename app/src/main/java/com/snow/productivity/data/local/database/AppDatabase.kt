package com.snow.productivity.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.snow.productivity.data.local.dao.NoteDao
import com.snow.productivity.data.local.dao.TaskDao
import com.snow.productivity.data.local.entity.Note
import com.snow.productivity.data.local.entity.Task

@Database(entities = [Note::class, Task::class], version = 1, exportSchema = true)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
    abstract fun taskDao(): TaskDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "productivity_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
