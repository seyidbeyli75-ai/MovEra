package com.example.movera.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [BookmarkedMovieEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MoveraDatabase : RoomDatabase() {
    abstract fun bookmarkDao(): BookmarkDao
}