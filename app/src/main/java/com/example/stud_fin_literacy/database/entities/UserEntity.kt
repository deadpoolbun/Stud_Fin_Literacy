package com.example.stud_fin_literacy.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val login: String,
    val name: String,
    val password: String,
    val createdAt: Long = System.currentTimeMillis()
)