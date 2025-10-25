package com.seuapp.pacote.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "my_items")
data class MyEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String
)
