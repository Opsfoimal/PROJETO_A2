package com.seuapp.pacote.repository

import com.seuapp.pacote.data.local.AppDatabase
import com.seuapp.pacote.data.local.MyEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MyRepository(private val db: AppDatabase) {
    private val dao = db.myDao()

    fun getAll(): Flow<List<MyEntity>> = dao.getAll()

    suspend fun insert(name: String) = withContext(Dispatchers.IO) {
        dao.insert(MyEntity(name = name))
    }
}
