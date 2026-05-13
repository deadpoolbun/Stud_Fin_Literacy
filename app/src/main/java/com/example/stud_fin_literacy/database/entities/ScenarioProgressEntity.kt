package com.example.stud_fin_literacy.database.entities

import androidx.room.Entity

@Entity(
    tableName = "scenario_progress",
    primaryKeys = ["userLogin", "scenarioName"]
)
data class ScenarioProgressEntity(
    val userLogin: String,
    val scenarioName: String,

    val money: Int,
    val knowledge: Int,
    val stress: Int,
    val day: Int,
    val actionsDone: Int,

    val progress: Float,
    val finished: Boolean,
    val win: Boolean,

    val updatedAt: Long = System.currentTimeMillis()
)