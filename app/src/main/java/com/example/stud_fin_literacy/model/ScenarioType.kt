package com.example.stud_fin_literacy.model

enum class ScenarioType(
    val title: String,
    val goal: String
) {
    BUDGET(
        "Личный бюджет",
        "Продержаться 15 дней и сохранить не меньше 2000 ₽"
    ),
    SECURITY(
        "Финансовая безопасность",
        "Набрать 10 знаний и избегать рискованных решений"
    ),
    SAVINGS(
        "Накопления",
        "Достичь суммы 10000 ₽"
    )
}