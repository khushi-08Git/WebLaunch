package com.example.weblaunch.di

import android.content.Context
import androidx.room.Room
import com.example.weblaunch.data.local.AppDatabase
import com.example.weblaunch.data.local.UrlDao
import com.example.weblaunch.data.repository.UrlRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "url_navigator_db"
        ).build()
    }

    @Provides
    fun provideUrlDao(
        database: AppDatabase
    ): UrlDao = database.urlDao()

    @Provides
    @Singleton
    fun provideUrlRepository(
        urlDao: UrlDao
    ): UrlRepository = UrlRepository(urlDao)
}