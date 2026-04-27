package com.example.stud_fin_literacy.model

data class TestQuestion(
    val question: String,
    val answers: List<String>,
    val correctIndex: Int,
    val explanation: String
)