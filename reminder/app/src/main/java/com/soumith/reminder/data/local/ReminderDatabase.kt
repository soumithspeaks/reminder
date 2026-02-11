package com.soumith.reminder.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.soumith.reminder.data.local.dao.CategoryDao
import com.soumith.reminder.data.local.dao.SubtaskDao
import com.soumith.reminder.data.local.dao.TaskDao
import com.soumith.reminder.data.local.entity.CategoryEntity
import com.soumith.reminder.data.local.entity.SubtaskEntity
import com.soumith.reminder.data.local.entity.TaskEntity

@Database(
    entities = [TaskEntity::class, CategoryEntity::class, SubtaskEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ReminderDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
    abstract fun categoryDao(): CategoryDao
    abstract fun subtaskDao(): SubtaskDao
    
    companion object {
        @Volatile
        private var INSTANCE: ReminderDatabase? = null
        
        fun getDatabase(context: Context): ReminderDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ReminderDatabase::class.java,
                    "reminder_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
