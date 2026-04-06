package com.example.stud_fin_literacy.model

enum class ScenarioType(
    val title: String,
    val goal: String
) {
    BUDGET(
        "Личный бюджет",
        "Сохранить баланс выше 2000₽ 15 дней"
    ),

    SECURITY(
        "Финансовая безопасность",
        "Набрать 10 знаний"
    ),

    SAVINGS(
        "Накопления",
        "Достичь 10000₽"
    )
}