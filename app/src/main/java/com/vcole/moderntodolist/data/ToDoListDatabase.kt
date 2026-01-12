package com.vcole.moderntodolist.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Item::class], version = 2, exportSchema = false)
abstract class ToDoListDatabase : RoomDatabase() {
    abstract fun itemDao(): ItemDao

    companion object {
        @Volatile
        private var Instance: ToDoListDatabase? = null

        fun getDatabase(context: Context): ToDoListDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext, // use applicationContext to avoid leaks
                    ToDoListDatabase::class.java,
                    "item_database"
                )
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
