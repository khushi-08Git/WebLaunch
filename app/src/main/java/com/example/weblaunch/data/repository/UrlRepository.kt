package com.example.weblaunch.data.repository

import com.example.weblaunch.data.local.UrlDao
import com.example.weblaunch.data.local.UrlEntity
import kotlinx.coroutines.flow.Flow

class UrlRepository(
    private val urlDao: UrlDao
) {

    suspend fun insertUrl(url: String) {
        urlDao.insertUrl(
            UrlEntity(
                url = url,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    fun getAllUrls(): Flow<List<UrlEntity>> {
        return urlDao.getAllUrls()
    }

    suspend fun deleteAllUrls() {
        urlDao.deleteAll()
    }
}