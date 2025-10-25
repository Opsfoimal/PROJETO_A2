package com.seuapp.pacote.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MyDao {
    @Query("SELECT * FROM my_items ORDER BY id DESC")
    fun getAll(): Flow<List<MyEntity>>

    @Insert
    suspend fun insert(item: MyEntity)
}
