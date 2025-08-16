package com.example.emsapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "items")
data class Item(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0, // default 0 for autoGenerate
    val name: String,
    val price: Double,
    val quantity: Int
)
