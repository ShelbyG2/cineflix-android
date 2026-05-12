package com.shelbyg2.cineflix.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.shelbyg2.cineflix.data.models.WatchHistoryItem

@Database(entities = [WatchHistoryItem::class], version = 1)
abstract class CineflixDatabase : RoomDatabase() {
    abstract fun watchHistoryDao(): WatchHistoryDao

    companion object {
        @Volatile
        private var instance: CineflixDatabase? = null

        fun getInstance(context: Context): CineflixDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    CineflixDatabase::class.java,
                    "cineflix_db"
                ).build().also { instance = it }
            }
        }
    }
}
