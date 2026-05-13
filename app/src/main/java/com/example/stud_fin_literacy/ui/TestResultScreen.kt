package com.example.stud_fin_literacy.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.ui.components.ScreenContainer

@Composable
fun TestResultScreen(
    score: Int,
    onMenu: () -> Unit
) {
    val level = when {
        score <= 1 -> "Начальный уровень"
        score == 2 -> "Средний уровень"
        else -> "Хороший уровень"
    }

    ScreenContainer {
        Text(
            text = "Результат теста",
            style = MaterialTheme.typography.headlineSmall
        )

        Text("Правильных ответов: $score")
        Text("Оценка: $level")

        Text(
            text = when (level) {
                "Начальный уровень" ->
                    "Рекомендуется начать со сценария «Личный бюджет» и изучить основные правила управления расходами."

                "Средний уровень" ->
                    "Рекомендуется пройти сценарий «Финансовая безопасность» и закрепить знания на практике."

                else ->
                    "Хороший результат. Можно переходить к сценарию «Накопления»."
            }
        )

        MainButton("Вернуться в меню") {
            onMenu()
        }
    }
}