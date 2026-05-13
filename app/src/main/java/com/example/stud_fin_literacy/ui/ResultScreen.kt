package com.example.stud_fin_literacy.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.ui.components.ScreenContainer

@Composable
fun ResultScreen(
    win: Boolean,
    score: Int,
    quality: String,
    onMenu: () -> Unit
) {
    ScreenContainer {
        Text(
            text = if (win) {
                "Сценарий успешно завершён!"
            } else {
                "Сценарий провален"
            },
            style = MaterialTheme.typography.headlineSmall
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Баллы: $score")
                Text("Качество прохождения: $quality")

                Text(
                    text = if (win) {
                        "Вы достигли цели сценария. Результат сохранится в разделе «Мой прогресс»."
                    } else {
                        "Попробуйте пройти сценарий ещё раз. Обратите внимание на баланс, стресс и знания."
                    }
                )
            }
        }

        MainButton("Вернуться в меню") {
            onMenu()
        }
    }
}