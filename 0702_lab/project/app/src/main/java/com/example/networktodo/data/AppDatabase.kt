package com.example.networktodo.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/** База локальных задач со схемой версии 1. */
@Database(entities = [Task::class, RemoteDeletion::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tasks(): TaskDao

    companion object {
        @Volatile private var instance: AppDatabase? = null

        /** Возвращает единственный экземпляр базы приложения для [context]. */
        fun getInstance(context: Context): AppDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext, AppDatabase::class.java, "network-tasks.db"
            ).build().also { instance = it }
        }
    }
}
