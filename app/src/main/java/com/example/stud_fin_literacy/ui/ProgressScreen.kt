package com.example.stud_fin_literacy.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import com.example.stud_fin_literacy.repository.AppRepository
import com.example.stud_fin_literacy.repository.ProgressSummary
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.ui.components.ScreenContainer

@Composable
fun ProgressScreen(
    userName: String,
    repository: AppRepository,
    onBack: () -> Unit
) {
    var summary by remember {
        mutableStateOf<ProgressSummary?>(null)
    }

    LaunchedEffect(userName) {
        summary = repository.loadProgressSummary(userName)
    }

    ScreenContainer {
        Text(
            text = "Мой прогресс",
            style = MaterialTheme.typography.headlineSmall
        )

        Text("Пользователь: $userName")

        val data = summary

        if (data == null) {
            Text("Загрузка данных...")
        } else {
            Text("Последний тест: ${data.lastTestLevel}")

            if (data.lastTestScore != null) {
                Text("Баллы за тест: ${data.lastTestScore}")
            }

            Text("Последний сценарий: ${data.lastScenarioTitle}")

            val scenarioResult = when (data.lastScenarioWin) {
                true -> "Сценарий завершён успешно"
                false -> "Сценарий провален"
                null -> "Нет результата сценария"
            }

            Text("Результат сценария: $scenarioResult")

            if (data.lastScenarioScore != null) {
                Text("Баллы сценария: ${data.lastScenarioScore}")
            }

            if (data.lastScenarioQuality != null) {
                Text("Качество прохождения: ${data.lastScenarioQuality}")
            }

            Text("Всего сценариев пройдено: ${data.totalScenarioCount}")

            Text("Персональная рекомендация:")

            val advice = when {
                data.lastTestScore == null ->
                    "Пройдите тест для первичной оценки финансовой грамотности."

                data.lastTestScore <= 1 ->
                    "Начните со сценария «Личный бюджет» и повторите базовые понятия."

                data.lastScenarioWin == false ->
                    "Повторите последний сценарий и обратите внимание на пояснения после ошибок."

                else ->
                    "Продолжайте проходить сценарии для закрепления навыков."
            }

            Text(advice)
        }

        MainButton("Назад") {
            onBack()
        }
    }
}