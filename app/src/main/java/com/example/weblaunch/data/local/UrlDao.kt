package com.example.weblaunch.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UrlDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUrl(urlEntity: UrlEntity)

    @Query("SELECT * FROM url_history ORDER BY timestamp DESC")
    fun getAllUrls(): Flow<List<UrlEntity>>

    @Query("DELETE FROM url_history")
    suspend fun deleteAll()
}