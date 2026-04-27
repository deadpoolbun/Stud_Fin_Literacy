package com.example.stud_fin_literacy.model

data class GameEvent(
    val text: String,
    val theory: String,
    val options: List<GameOption>
)

data class GameOption(
    val title: String,
    val moneyChange: Int = 0,
    val knowledgeChange: Int = 0,
    val stressChange: Int = 0,
    val feedback: ActionFeedback
)