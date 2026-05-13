package com.example.stud_fin_literacy.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "test_results")
data class TestResultEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val userLogin: String,
    val score: Int,
    val level: String,

    val completedAt: Long = System.currentTimeMillis()
)