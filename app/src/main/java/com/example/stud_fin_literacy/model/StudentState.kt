package com.example.stud_fin_literacy.model

import kotlinx.serialization.Serializable

@Serializable
data class StudentState(
    val money: Int = 3000,
    val knowledge: Int = 0,
    val stress: Int = 0,
    val day: Int = 1,
    val actionsDone: Int = 0
)