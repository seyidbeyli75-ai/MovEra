package com.example.movera.di

import android.content.Context
import androidx.room.Room
import com.example.movera.data.local.BookmarkDao
import com.example.movera.data.local.MoveraDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideMoveraDatabase(
        @ApplicationContext context: Context
    ): MoveraDatabase {
        return Room.databaseBuilder(
            context,
            MoveraDatabase::class.java,
            "movera_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideBookmarkDao(
        database: MoveraDatabase
    ): BookmarkDao {
        return database.bookmarkDao()
    }
}