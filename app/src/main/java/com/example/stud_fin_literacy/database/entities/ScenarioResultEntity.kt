package com.example.stud_fin_literacy.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scenario_results")
data class ScenarioResultEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val userLogin: String,
    val scenarioTitle: String,
    val win: Boolean,
    val score: Int,
    val quality: String,

    val completedAt: Long = System.currentTimeMillis()
)