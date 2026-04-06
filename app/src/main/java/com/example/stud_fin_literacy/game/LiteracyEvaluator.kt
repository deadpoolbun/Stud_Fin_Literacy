package com.example.stud_fin_literacy.game

class LiteracyEvaluator {

    fun evaluate(score: Int): String =
        when {
            score < 30 -> "Низкий уровень"
            score < 70 -> "Средний уровень"
            else -> "Высокий уровень"
        }
}